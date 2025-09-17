package com.example;

import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * 带依赖、依赖冲突复杂的项目
 * <p> 与 assembly 相比，shade 会重新打包 class，避免依赖冲突
 * <p>
 *  by  zhang.Z  <p>
 *  2024-07-05
 */
public class ShadeMain {
    public static void main(String[] args) {
        List<Integer> list =  new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            list.add(i);
        }
        System.out.println(JSONObject.toJSONString(list));
    }
}
