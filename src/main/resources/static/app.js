const API_BASE = '/api/prompts';

const state = {
    prompts: [],
    selectedId: null,
    categories: []
};

const promptList = document.getElementById('promptList');
const detailPanel = document.getElementById('detailPanel');
const listCount = document.getElementById('listCount');
const statsGrid = document.getElementById('statsGrid');
const formModal = document.getElementById('formModal');
const promptForm = document.getElementById('promptForm');
const modalTitle = document.getElementById('modalTitle');
const categoryFilter = document.getElementById('categoryFilter');
const searchInput = document.getElementById('keywordInput');

const statusMap = {
    ACTIVE: '启用',
    DRAFT: '草稿',
    ARCHIVED: '归档'
};

const difficultyMap = {
    BEGINNER: '入门',
    INTERMEDIATE: '进阶',
    ADVANCED: '高级'
};

function debounce(fn, delay = 300) {
    let timer = null;
    return (...args) => {
        clearTimeout(timer);
        timer = setTimeout(() => fn(...args), delay);
    };
}

async function request(url, options = {}) {
    const response = await fetch(url, options);
    let data = null;

    const contentType = response.headers.get('content-type') || '';
    if (contentType.includes('application/json')) {
        data = await response.json();
    }

    if (!response.ok) {
        throw new Error(data?.message || '请求失败，请稍后重试');
    }

    return data;
}

document.getElementById('openCreateBtn').addEventListener('click', () => openModal());
document.getElementById('closeModalBtn').addEventListener('click', closeModal);
document.getElementById('cancelBtn').addEventListener('click', closeModal);
document.getElementById('searchBtn').addEventListener('click', () => loadPrompts().catch(handleError));
searchInput.addEventListener('input', debounce(() => loadPrompts().catch(handleError), 250));
promptForm.addEventListener('submit', (event) => submitForm(event).catch(handleError));

async function init() {
    await Promise.all([loadStats(), loadCategories(), loadPrompts()]);
}

async function loadPrompts() {
    const keyword = searchInput.value.trim();
    const category = categoryFilter.value;
    const favorite = document.getElementById('favoriteOnly').checked;

    const params = new URLSearchParams();
    if (keyword) params.append('keyword', keyword);
    if (category) params.append('category', category);
    if (favorite) params.append('favorite', 'true');

    state.prompts = await request(`${API_BASE}?${params.toString()}`);
    listCount.textContent = `${state.prompts.length} 条记录`;
    renderPromptList();

    if (state.prompts.length === 0) {
        state.selectedId = null;
        detailPanel.innerHTML = '<div class="empty-state">暂无符合条件的 Prompt</div>';
        return;
    }

    const selectedExists = state.prompts.some(item => item.id === state.selectedId);
    if (!selectedExists) {
        state.selectedId = state.prompts[0].id;
    }
    renderDetail();
}

async function loadStats() {
    const stats = await request(`${API_BASE}/dashboard/stats`);
    const cards = [
        ['Prompt 总数', stats.totalPrompts],
        ['收藏数量', stats.favoritePrompts],
        ['启用状态', stats.activePrompts],
        ['累计使用', stats.totalUseCount]
    ];

    statsGrid.innerHTML = cards.map(([label, value]) => `
        <article class="stat-card">
            <p>${label}</p>
            <h3>${value}</h3>
        </article>
    `).join('');
}

async function loadCategories() {
    state.categories = await request(`${API_BASE}/meta/categories`);
    categoryFilter.innerHTML = '<option value="">全部分类</option>' + state.categories
        .map(item => `<option value="${item}">${item}</option>`)
        .join('');
}

function renderPromptList() {
    promptList.innerHTML = state.prompts.map(prompt => `
        <article class="prompt-item ${prompt.id === state.selectedId ? 'active' : ''}" data-id="${prompt.id}">
            <div class="prompt-top">
                <span class="badge">${escapeHtml(prompt.category)}</span>
                <span class="badge">${difficultyMap[prompt.difficulty] || prompt.difficulty}</span>
                ${prompt.favorite ? '<span class="badge">★ 收藏</span>' : ''}
            </div>
            <h4>${escapeHtml(prompt.title)}</h4>
            <p>${escapeHtml(prompt.summary)}</p>
            <div class="tag-list">
                ${(prompt.tags || []).slice(0, 4).map(tag => `<span class="tag"># ${escapeHtml(tag)}</span>`).join('')}
            </div>
        </article>
    `).join('');

    document.querySelectorAll('.prompt-item').forEach(item => {
        item.addEventListener('click', () => {
            state.selectedId = Number(item.dataset.id);
            renderPromptList();
            renderDetail();
        });
    });
}

function renderDetail() {
    const prompt = state.prompts.find(item => item.id === state.selectedId);
    if (!prompt) {
        detailPanel.innerHTML = '<div class="empty-state">未找到对应 Prompt</div>';
        return;
    }

    detailPanel.innerHTML = `
        <div class="detail-card">
            <div>
                <div class="detail-meta">
                    <span class="badge">${escapeHtml(prompt.category)}</span>
                    <span class="badge">${escapeHtml(prompt.scenario)}</span>
                    <span class="badge">${statusMap[prompt.status] || prompt.status}</span>
                    <span class="badge">${difficultyMap[prompt.difficulty] || prompt.difficulty}</span>
                </div>
                <h3 class="detail-title">${escapeHtml(prompt.title)}</h3>
                <p class="detail-summary">${escapeHtml(prompt.summary)}</p>
            </div>

            <div class="meta-line">推荐模型：${escapeHtml(prompt.modelSuggestion || '未填写')} ｜ 来源：${escapeHtml(prompt.source || '未填写')} ｜ 使用次数：${prompt.useCount}</div>
            <div class="tag-list">${(prompt.tags || []).map(tag => `<span class="tag"># ${escapeHtml(tag)}</span>`).join('')}</div>
            <div class="detail-content">${escapeHtml(prompt.content)}</div>
            <div class="detail-body">备注：${escapeHtml(prompt.notes || '暂无备注')}</div>
            <div class="detail-actions">
                <button class="action-btn" onclick="toggleFavorite(${prompt.id})">${prompt.favorite ? '取消收藏' : '加入收藏'}</button>
                <button class="action-btn" onclick="increaseUse(${prompt.id})">+1 使用次数</button>
                <button class="action-btn" onclick="editPrompt(${prompt.id})">编辑</button>
                <button class="action-btn delete-btn" onclick="deletePrompt(${prompt.id})">删除</button>
            </div>
        </div>
    `;
}

function openModal(prompt = null) {
    formModal.classList.remove('hidden');
    promptForm.reset();
    document.getElementById('promptId').value = prompt?.id || '';
    modalTitle.textContent = prompt ? '编辑 Prompt' : '新建 Prompt';

    if (!prompt) {
        document.getElementById('useCount').value = 0;
        return;
    }

    document.getElementById('title').value = prompt.title;
    document.getElementById('category').value = prompt.category;
    document.getElementById('scenario').value = prompt.scenario;
    document.getElementById('modelSuggestion').value = prompt.modelSuggestion || '';
    document.getElementById('difficulty').value = prompt.difficulty;
    document.getElementById('status').value = prompt.status;
    document.getElementById('source').value = prompt.source || '';
    document.getElementById('useCount').value = prompt.useCount || 0;
    document.getElementById('summary').value = prompt.summary;
    document.getElementById('tags').value = (prompt.tags || []).join(', ');
    document.getElementById('content').value = prompt.content;
    document.getElementById('notes').value = prompt.notes || '';
    document.getElementById('favorite').checked = !!prompt.favorite;
}

function closeModal() {
    formModal.classList.add('hidden');
}

function handleError(error) {
    console.error(error);
    showToast(error.message || '操作失败，请稍后重试', true);
}

async function submitForm(event) {
    event.preventDefault();
    const id = document.getElementById('promptId').value;
    const payload = {
        title: document.getElementById('title').value.trim(),
        category: document.getElementById('category').value.trim(),
        scenario: document.getElementById('scenario').value.trim(),
        summary: document.getElementById('summary').value.trim(),
        content: document.getElementById('content').value.trim(),
        modelSuggestion: document.getElementById('modelSuggestion').value.trim(),
        difficulty: document.getElementById('difficulty').value,
        status: document.getElementById('status').value,
        favorite: document.getElementById('favorite').checked,
        useCount: Number(document.getElementById('useCount').value || 0),
        source: document.getElementById('source').value.trim(),
        notes: document.getElementById('notes').value.trim(),
        tags: document.getElementById('tags').value.split(',').map(tag => tag.trim()).filter(Boolean)
    };

    const url = id ? `${API_BASE}/${id}` : API_BASE;
    const method = id ? 'PUT' : 'POST';
    const savedPrompt = await request(url, {
        method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    });

    state.selectedId = savedPrompt.id;
    closeModal();
    showToast(id ? 'Prompt 已更新' : 'Prompt 已创建');
    await refreshAll();
}

async function toggleFavorite(id) {
    await request(`${API_BASE}/${id}/favorite`, { method: 'PATCH' });
    showToast('收藏状态已更新');
    await refreshAll();
}

async function increaseUse(id) {
    await request(`${API_BASE}/${id}/use`, { method: 'PATCH' });
    showToast('使用次数已增加');
    await refreshAll();
}

function editPrompt(id) {
    const prompt = state.prompts.find(item => item.id === id);
    if (prompt) {
        openModal(prompt);
    }
}

async function deletePrompt(id) {
    if (!window.confirm('确认删除该 Prompt 吗？')) {
        return;
    }
    await request(`${API_BASE}/${id}`, { method: 'DELETE' });
    showToast('Prompt 已删除');
    await refreshAll();
}

async function refreshAll() {
    await Promise.all([loadStats(), loadCategories(), loadPrompts()]);
}

function showToast(message, isError = false) {
    const toast = document.createElement('div');
    toast.className = `toast${isError ? ' error' : ''}`;
    toast.textContent = message;
    document.body.appendChild(toast);
    setTimeout(() => toast.remove(), 2200);
}

function escapeHtml(value) {
    return String(value)
        .replaceAll('&', '&amp;')
        .replaceAll('<', '&lt;')
        .replaceAll('>', '&gt;')
        .replaceAll('"', '&quot;')
        .replaceAll("'", '&#39;');
}

window.toggleFavorite = (id) => toggleFavorite(id).catch(handleError);
window.increaseUse = (id) => increaseUse(id).catch(handleError);
window.editPrompt = editPrompt;
window.deletePrompt = (id) => deletePrompt(id).catch(handleError);

init().catch(handleError);
