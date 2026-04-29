	package com.contus.application.dto;


	import java.io.Serializable;
import java.util.List;
	import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
	
    @Data
	@Getter
	@AllArgsConstructor
	public class SimplePageResponse<T> implements Serializable{

	    private List<T> content;
	    private int currentPage;
	    private int totalPages;
	}
