package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.demo.entity.Restaurant;
// RestaurantSearchForm.javaから
import com.example.demo.form.RestaurantSearchForm;

@Controller
public class RestaurantListController {
  // ___最初のリクエスト, ゲットリクエストとする__
  @GetMapping("/top")
  private String restaurantList(@ModelAttribute RestaurantSearchForm form) {

    return "restaurant-list";
  }

  // ___検索リクエスト, ポストリクエストとする__
  @PostMapping("restaurant-search")
  private String restaurantSearch(@ModelAttribute RestaurantSearchForm form, Model model) {

  // ======仮で作成するリストデータ
  List<Restaurant> list = new ArrayList<Restaurant>();
  list.add(new Restaurant(1, "店舗１", "キャッチ１", 3.5));
  list.add(new Restaurant(2, "店舗２", "キャッチ２", 0.0));
  list.add(new Restaurant(3, "店舗３", "キャッチ３", 4.4444));
  // ======テストデータここまで

    model.addAttribute("restaurantList", list);
    return "restaurant-list";
  }
}
/*
テストデータ生成の説明
ジェネリクス（Generics）とは、クラスやメソッドで扱うデータ型をあとから指定できるようにし、コンパイル時に型チェックを行う仕組み
ジェネリクスがRestaurantのリストを定義
実装はアレイリストでjava.util パッケージにある要素数を後から自由に増減できる可変長のリストクラスを使用
Restaurantオブジェクトを3件追加する
AllArgsConstructorで Lombokのアノテーションでクラスの全てのフィールドを引数に受け取るコンストラクタを自動生成
された初期化コンストラクタを使用する
ニューしてリスト変数に追加している
*/