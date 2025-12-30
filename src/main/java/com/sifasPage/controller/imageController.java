package com.sifasPage.controller;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;

@RestController
public class imageController {

	// 카드 풀 이미지 1800*900
	@GetMapping(value = "image/card/{imagename}", produces = MediaType.IMAGE_JPEG_VALUE)
	public ResponseEntity<byte[]> cardImage(@PathVariable("imagename") String imagename) throws IOException {
		System.out.println(imagename + " 가져감.");
		InputStream imageStream = new FileInputStream("images/card/" + imagename);
		byte[] imageByteArray = imageStream.readAllBytes();
		imageStream.close();
		return new ResponseEntity<byte[]>(imageByteArray, HttpStatus.OK);
	}

	// 카드 아이콘 128*128
	@GetMapping(value = "image/cardIcon/{imagename}", produces = MediaType.IMAGE_PNG_VALUE)
	public ResponseEntity<byte[]> cardIcon(@PathVariable("imagename") String imagename) throws IOException {
		System.out.println(imagename + " 가져감.");
		InputStream imageStream = new FileInputStream("images/cardIcon/" + imagename);
		byte[] imageByteArray = imageStream.readAllBytes();
		imageStream.close();
		return new ResponseEntity<byte[]>(imageByteArray, HttpStatus.OK);
	}

	// 의상 이미지
	@GetMapping(value = "image/suit/{imagename}", produces = MediaType.IMAGE_PNG_VALUE)
	public ResponseEntity<byte[]> suit(@PathVariable("imagename") String imagename) throws IOException {
		System.out.println(imagename + " 가져감.");
		InputStream imageStream = new FileInputStream("images/suit/" + imagename);
		byte[] imageByteArray = imageStream.readAllBytes();
		imageStream.close();
		return new ResponseEntity<byte[]>(imageByteArray, HttpStatus.OK);
	}

	// 안쓰는데 이거도 카드 풀 이미지
	@GetMapping(value = "/image/view", produces = MediaType.IMAGE_PNG_VALUE)
	public @ResponseBody byte[] getImage(@RequestParam("file") String file) throws IOException {
		System.out.println("gd");
		FileInputStream fis = null;

		ByteArrayOutputStream baos = new ByteArrayOutputStream();

		String fileDir = "images/card/" + file; // 파일경로

		try {
			fis = new FileInputStream(fileDir);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		int readCount = 0;
		byte[] buffer = new byte[1024];
		byte[] fileArray = null;

		try {
			while ((readCount = fis.read(buffer)) != -1) {
				baos.write(buffer, 0, readCount);
			}
			fileArray = baos.toByteArray();
			fis.close();
			baos.close();
		} catch (IOException e) {
			throw new RuntimeException("File Error");
		}
		return fileArray;
	}

	// 메인 화면
	@PostMapping("/api/main")
	public ResponseEntity<Object> test(@RequestParam Map<String, String> param, @RequestBody String requestData) {
		JsonArray jsonArray = null;

		String json = "";

		try {
			ArrayList<String> a = new ArrayList<String>();
			param.entrySet().forEach(entry -> {
				System.out.println(entry.getKey() + " = " + entry.getValue());
				a.add(entry.getKey() + "=" + entry.getValue());
			});
			int page = Integer.parseInt(param.get("page"));

			FileReader file = new FileReader("C:/Users/Administrator/Desktop/SIFAS/sifas_page/sifas/public/cache.json");

			jsonArray = (JsonArray) JsonParser.parseReader(file);
			ArrayList<?> array = new Gson().fromJson(jsonArray, ArrayList.class);

			Collections.reverse(array);

			List<?> subArray = array.subList(page, page + 15);

//			System.out.println(subArray.size());

			json = new Gson().toJson(subArray);

			file.close();

		} catch (Exception ex) {
			System.out.println("Exception!");
		}
		return new ResponseEntity<Object>(json, HttpStatus.OK);
	}
}
