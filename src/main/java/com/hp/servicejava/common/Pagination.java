package com.hp.servicejava.common;

/** Pagination metadata for list responses. Null when a response is not paginated. */
public record Pagination(long page, long size, long total, long totalPages) {
    public static Pagination of(long page, long size, long total) {
        long pages = size <= 0 ? 0 : (total + size - 1) / size;
        return new Pagination(page, size, total, pages);
    }
}
