package com.inboproject.projectstudy.common;

import java.util.Date;

public class BoardVO {
    public void setSeq(int seq) {
        this.seq = seq;
    }

    @Override
    public String toString() {
        return "BoardVO{" +
                "seq=" + seq +
                ", title='" + title + '\'' +
                ", writer='" + writer + '\'' +
                ", content='" + content + '\'' +
                ", CreateDate=" + CreateDate +
                ", cnt=" + cnt +
                '}';
    }

    public int getSeq() {
        return seq;
    }

    public String getTitle() {
        return title;
    }

    public String getWriter() {
        return writer;
    }

    public String getContent() {
        return content;
    }

    public Date getCreateDate() {
        return CreateDate;
    }

    public int getCnt() {
        return cnt;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setWriter(String writer) {
        this.writer = writer;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreateDate(Date createDate) {
        CreateDate = createDate;
    }

    public void setCnt(int cnt) {
        this.cnt = cnt;
    }

    private int seq;
    private String title;
    private String writer;
    private String content;
    private Date CreateDate = new Date();
    private int cnt = 0;
}
