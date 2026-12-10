package com.knowvault.model;
public abstract class KnowledgeItem implements Identifiable, Comparable<KnowledgeItem> {
    private final long id; private final String title;
    protected KnowledgeItem(long id, String title) { this.id=id; this.title=title; }
    public long id() { return id; } public String title() { return title; }
    public abstract String summary();
    public int compareTo(KnowledgeItem other) { return title.compareToIgnoreCase(other.title); }
}
