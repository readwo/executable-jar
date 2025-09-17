package com.example;

import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * 程序入口
 * <p>
 * <p>
 *  by  zhang.Z  <p>
 *  2024-07-09
 */
public class MainApp {

    public static void main(String[] args) {
        List<Integer> list =  new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            list.add(i);
        }
        System.out.println(JSONObject.toJSONString(list));
    }
}
