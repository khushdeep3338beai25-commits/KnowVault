package com.knowvault.model;
public final class Note extends KnowledgeItem {
    private final String content;
    public Note(long id, String title, String content) { super(id,title); this.content=content; }
    public String content() { return content; }
    @Override public String summary() { return content.length()>100 ? content.substring(0,100)+"…" : content; }
}
