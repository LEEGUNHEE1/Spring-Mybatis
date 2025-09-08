package com.jdbc.dao;

import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.mybatis.spring.SqlSessionTemplate;

import com.jdbc.dto.BoardDTO;

public class BoardDAO {
	
	//DI
	private SqlSessionTemplate sessionTemplate;
	
	public void setSessionTemplate(SqlSessionTemplate sessionTemplate) throws Exception{
		this.sessionTemplate=sessionTemplate;
		
	}
	
	//num의 최댓값
	public int getMaxNum() {
		
		int maxNum = sessionTemplate.selectOne("com.board.maxNum");
	
		return maxNum;
	}
	
	
	//입력
	public void insertData(BoardDTO dto) {
		
		sessionTemplate.insert("com.board.insert",dto);
	}
	
	//전체 데이터 갯수 -> 검색 추가
	public int getDataCount(String searchKey, String searchValue) {
		
		Map<String, Object> params = new HashMap<String, Object>();
		
		params.put("searchKey", searchKey);
		params.put("searchValue", searchValue);
		
		int totalCount = sessionTemplate.selectOne("com.board.getDataCount",params);
		
		return totalCount;
	}
	
	
	
	//페이지 별로 표시할 데이터, 검색기능 추가
	public List<BoardDTO> getLists(int start,int end, String searchKey,String searchValue){
		
		List<BoardDTO> lists = new ArrayList<BoardDTO>();
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("start", start);
		params.put("end", end);
		params.put("searchKey", searchKey);
		params.put("searchValue", searchValue);
		
		lists = sessionTemplate.selectList("com.board.getLists", params);
		
		return lists;
		
	}
	
	
	//조회수 증가
	
	public void updateHitCount(int num) {
		
		sessionTemplate.selectOne("com.board.updateHitCount",num);
		
	}
	
	//num으로 조회한 한개의 데이터
	public BoardDTO getReadData(int num) {
		
		BoardDTO dto = sessionTemplate.selectOne("com.board.getReadData",num); 	
				
		return dto;
	}
	
	//글 수정
	public void updateData(BoardDTO dto) {
		
		sessionTemplate.update("com.board.updateData",dto);	
	}
	
	
	
	
	//삭제
	public void deleteData(int num) {
		
		sessionTemplate.update("com.board.deleteData",num);
		
	}
	
	
	
	
	
	
	

}
