package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller //コントローラを表すアノテーション コントローラの立ち上げ(リクエストを受け付ける)
public class HelloController {
	@GetMapping({ "/", "/test" }) //GETリクエストを受け取るURL、この中のURLパターンがきたらメソッド実行
	public String index() {// main以外なら何でも名前ok
		// hello.htmlを出力する　
		return "hello";
	}

	@GetMapping("/hello") // GETリクエストを受け取るURLを指定
	public String hello(@RequestParam String msg, Model model) {//msgがパラメータとなる localhost:8080/hello?msg=パラメータ値
		// modelはHTMLに挿入するデータを管理、HTML内に動的にデータを埋め込む
		model.addAttribute("memo", msg); //保管してくれるやつ
		//addAttribute()メソッドでThymeleafにデータを渡す

		// hello.htmlを出力 出力（ビュー）したいもの
		//Modelの属性は出力するThymeleaf内で取得して表示できる
		return "hello";
	}

	@PostMapping("/hello") // GETリクエストを受け取るURLを指定
	public String helloByPost(@RequestParam String msg, Model model) {
		model.addAttribute("memo", msg);

		// hello.htmlを出力
		return "helloPost";
	}
}
