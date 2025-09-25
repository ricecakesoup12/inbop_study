// src/main/java/com/example/demo/dto/PersonRequest.java
package com.inboproject.projectstudy.common.dto;

import java.util.Map;

public class PersonRequest {
    private Meta meta;
    private Map<String, Object> person; // key-value 자유롭게 받기

    // ✅ nested static class
    public static class Meta {
        private String version;
        private String generated_at;
        private String locale;

        // getter/setter
        public String getVersion() { return version; }
        public void setVersion(String version) { this.version = version; }

        public String getGenerated_at() { return generated_at; }
        public void setGenerated_at(String generated_at) { this.generated_at = generated_at; }

        public String getLocale() { return locale; }
        public void setLocale(String locale) { this.locale = locale; }
    }

    // getter/setter
    public Meta getMeta() { return meta; }
    public void setMeta(Meta meta) { this.meta = meta; }

    public Map<String, Object> getPerson() { return person; }
    public void setPerson(Map<String, Object> person) { this.person = person; }
}
