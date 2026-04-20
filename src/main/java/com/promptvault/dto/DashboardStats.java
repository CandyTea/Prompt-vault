package com.promptvault.dto;

import java.util.List;

public class DashboardStats {

    private long totalPrompts;
    private long favoritePrompts;
    private long activePrompts;
    private long totalUseCount;
    private List<String> hotCategories;

    public DashboardStats(long totalPrompts, long favoritePrompts, long activePrompts, long totalUseCount, List<String> hotCategories) {
        this.totalPrompts = totalPrompts;
        this.favoritePrompts = favoritePrompts;
        this.activePrompts = activePrompts;
        this.totalUseCount = totalUseCount;
        this.hotCategories = hotCategories;
    }

    public long getTotalPrompts() {
        return totalPrompts;
    }

    public void setTotalPrompts(long totalPrompts) {
        this.totalPrompts = totalPrompts;
    }

    public long getFavoritePrompts() {
        return favoritePrompts;
    }

    public void setFavoritePrompts(long favoritePrompts) {
        this.favoritePrompts = favoritePrompts;
    }

    public long getActivePrompts() {
        return activePrompts;
    }

    public void setActivePrompts(long activePrompts) {
        this.activePrompts = activePrompts;
    }

    public long getTotalUseCount() {
        return totalUseCount;
    }

    public void setTotalUseCount(long totalUseCount) {
        this.totalUseCount = totalUseCount;
    }

    public List<String> getHotCategories() {
        return hotCategories;
    }

    public void setHotCategories(List<String> hotCategories) {
        this.hotCategories = hotCategories;
    }
}
