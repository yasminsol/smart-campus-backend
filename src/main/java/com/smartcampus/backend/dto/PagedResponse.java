package com.smartcampus.backend.dto;

import java.util.List;

public class PagedResponse<T> {

    private List<T> items;
    private int currentPage;
    private int pageSize;
    private long totalItems;
    private int totalPages;

    public PagedResponse(){
    }

    public PagedResponse(List<T> items,int currentPage,int pageSize,long totalItems,int totalPages){
        this.items=items;
        this.currentPage=currentPage;
        this.pageSize=pageSize;
        this.totalItems=totalItems;
        this.totalPages=totalPages;
    }


    public List<T> getItems() {
        return items;
    }

    public void setItems(List<T> items) {
        this.items = items;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public long getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(long totalItems) {
        this.totalItems = totalItems;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
}
