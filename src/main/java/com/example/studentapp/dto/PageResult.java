package com.example.studentapp.dto;

import lombok.Data;
import java.util.List;

@Data
public class PageResult<T> {
    private long total;       // 总记录数
    private int page;         // 当前页
    private int size;         // 每页大小
    private int totalPages;   // 总页数
    private List<T> records;  // 当前页数据列表

    public PageResult() {}

    public PageResult(long total, int page, int size, int totalPages, List<T> records) {
        this.total = total;
        this.page = page;
        this.size = size;
        this.totalPages = totalPages;
        this.records = records;
    }
}
