package com.example.springkadaiform.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class ContactForm {
	@NotBlank(message = "お名前を入力してください。")
	private String name;
	
	@Email(message = "メールアドレスの入力形式が正しくありません。")
	@NotBlank(message = "メールアドレスを入力してください。")
	private String email;
	
	@NotBlank(message = "お問い合わせ内容を入力してください。")
	private String message;
}
