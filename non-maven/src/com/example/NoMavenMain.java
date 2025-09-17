package com.example;

import com.example.vo.AppVO;

import java.time.LocalDateTime;

/**
 * 传统java项目
 * <p> 非maven方式、自己配置依赖等
 * <p>
 * 2025/9/10 <p>
 * Zhang.Z
 */
public class NoMavenMain {

    public static void main(String[] args) {
        System.out.println(LocalDateTime.now());
        System.out.println("--------------");
        AppVO vo = new AppVO();
        vo.setName("传统java项目");
        vo.setVersion(1.0);

        System.out.println(vo);

    }
}
