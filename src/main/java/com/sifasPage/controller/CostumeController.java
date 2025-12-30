package com.sifasPage.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.sifasPage.tools.EtcHelper;

@RestController
public class CostumeController {

	// fbx
	@GetMapping(value = "/costume/model/{model}")
	public ResponseEntity<byte[]> model(@PathVariable("model") String model) throws IOException {
		System.out.println(model + ".fbx 가져감.");
		try {
			InputStream imageStream = new FileInputStream(
					"D:/스쿠페스 시리즈/스쿠스타 모델링/models/" + model + "/model.fbx");
			byte[] imageByteArray = imageStream.readAllBytes();
			imageStream.close();
			return new ResponseEntity<byte[]>(imageByteArray, HttpStatus.OK);
		} catch (FileNotFoundException ex) {

		} catch (Exception ex) {

		}
		return new ResponseEntity<byte[]>("Access denied.".getBytes(), HttpStatus.OK);
	}

	// 바디, 헤드 텍스쳐
	@GetMapping(value = "/costume/texture/{model}/{texture}", produces = MediaType.IMAGE_PNG_VALUE)
	public ResponseEntity<byte[]> model(@PathVariable("model") String model, @PathVariable("texture") String texture)
			throws IOException {
		System.out.println(model + "/" + texture + ".png 가져감.");
		String dir = "D:/스쿠페스 시리즈/스쿠스타 모델링/models/" + model;
		try {
			if (texture.contains("_c1")) {
				dir += "/Texture2D";
			}
			InputStream imageStream = new FileInputStream(EtcHelper.GetFiles(dir, "ch*_co*_" + texture + ".png")[0]);
			byte[] imageByteArray = imageStream.readAllBytes();
			imageStream.close();
			return new ResponseEntity<byte[]>(imageByteArray, HttpStatus.OK);
		} catch (FileNotFoundException ex) {
			ex.printStackTrace();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new ResponseEntity<byte[]>("Access denied.".getBytes(), HttpStatus.OK);
	}
	
	// 모델 정보
	@PostMapping("/costume/info/{id}")
	public ResponseEntity<Object> modelInfo(@RequestParam Map<String, String> param, @PathVariable String id) {

		JsonArray jsonArray = new JsonArray();
		
		JsonObject json = new JsonObject();
		         
		try {
			ArrayList<String> a = new ArrayList<String>();
			param.entrySet().forEach(entry -> {
				System.out.println(entry.getKey() + " = " + entry.getValue());
				a.add(entry.getKey() + "=" + entry.getValue());
			});

			File file = new File("D:/스쿠페스 시리즈/스쿠스타 모델링/models/" + id + "/model.fbx");
			
			if (file.exists()) {
				json.addProperty("exists", true);
			} else {
				json.addProperty("exists", false);
			}

			File file2 = new File("D:/스쿠페스 시리즈/스쿠스타 모델링/models/" + id + "/Texture2D");
			
			if (file2.exists() && file2.isDirectory()) {
				json.addProperty("irochi", true);
			} else {
				json.addProperty("irochi", false);
			}
			jsonArray.add(json);
			
		} catch (Exception ex) {
			System.out.println("Exception!");
		}
		System.out.println(jsonArray.toString());
		return new ResponseEntity<Object>(jsonArray.toString(),
				HttpStatus.OK);
	}
}
