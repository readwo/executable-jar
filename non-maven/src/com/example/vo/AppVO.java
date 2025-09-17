package com.example.vo;

/**
 * 普通vo类
 * <p>
 * <p>
 * 2025/9/10 <p>
 * Zhang.Z
 */
public class AppVO {

    private String name ;

    private double version;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getVersion() {
        return version;
    }

    public void setVersion(double version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "AppVO{" +
                "name='" + name + '\'' +
                ", version=" + version +
                '}';
    }
}
