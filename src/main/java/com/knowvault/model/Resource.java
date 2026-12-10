package com.knowvault.model;
public final class Resource extends KnowledgeItem {
    private final String description, url;
    public Resource(long id, String title, String description, String url) { super(id,title); this.description=description; this.url=url; }
    public String url() { return url; }
    @Override public String summary() { return description; }
}
