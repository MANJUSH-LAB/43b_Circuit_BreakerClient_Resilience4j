package com.mkorg.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

import com.mkorg.service.BookService;

@RestController
public class ReadingApplicationController {
	@Autowired
	  private BookService bookService;
	
//	@GetMapping(value="/reading")
//	public Mono<String> toRead1() {
//	      return WebClient.builder().build()
//	      .get().uri("http://localhost:8090/recommended/reading").retrieve()
//	      .bodyToMono(String.class);
//	  }
	@GetMapping("/to-read")
	  public Mono<String> toRead() {
	    return bookService.readingList();
	  }
}
