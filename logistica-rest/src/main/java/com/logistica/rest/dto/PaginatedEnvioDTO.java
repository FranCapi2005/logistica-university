package com.logistica.rest.dto;

import java.util.List;

/**
 * Respuesta paginada para listados de envíos (R2).
 */
public class PaginatedEnvioDTO {

    private List<EnvioDTO> content;
    private int page;
    private int size;
    private long total;

    public PaginatedEnvioDTO() {}

    public PaginatedEnvioDTO(List<EnvioDTO> content, int page, int size, long total) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.total = total;
    }

    public List<EnvioDTO> getContent() { return content; }
    public void setContent(List<EnvioDTO> content) { this.content = content; }
    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }
}
