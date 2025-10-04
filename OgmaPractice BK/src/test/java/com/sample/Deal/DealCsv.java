package com.sample.Deal;

import static org.junit.jupiter.api.Assertions.*;

import org.dbunit.database.IDatabaseConnection;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.base.UnitTestBase;
import com.cms.service.Deal.DealService;

@SuppressWarnings("rawtypes")
@RunWith(SpringRunner.class)  
@SpringBootTest
public class DealCsv
{
	private static IDatabaseConnection conn;

	private final static String path = "src\\test\\data\\Deal\\";
	/* テストデータを登録する */
    @BeforeAll
    public static void init() throws Exception {
    	conn = UnitTestBase.connect();
		//CSVデータを取り込む
    	UnitTestBase.clearData(path,conn);
	}
    
    @AfterAll
    public static void closeConnection() throws Exception {
    	UnitTestBase.clearData(path,conn);
		//CSVデータを取り込む
    	UnitTestBase.closeConnection(conn);
	}
	@Autowired
	DealService service;
   
    /**
     * 正常パターン（複数件が登録される）
     * 
     * ※全レコード抽出
     */
    @Test
    public void testDealCsv_01_OK() 
    {
    	
		try {
			int registCount = service.registCsvToMySql(path+"market_sales.csv", 9);
	    	assertEquals(6, registCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
    	
    }
    
    /**
     * 異常終了（ファイルが設定されない。）
     * 
     */
    @Test
    public void testDealCsv_01_NG() {
    	try {
			service.registCsvToMySql("", 9);
		} catch (Exception e) {
	    	assertEquals("ファイルが指定されません", e.getMessage());
		}
    }
    
    /**
     * 異常終了（空白ファイル）
     * 
     */
    @Test
    public void testDealCsv_02_NG() {
    	try {
			service.registCsvToMySql(path+"testDealCsv_NG02.csv", 9);
		} catch (Exception e) {
			assertEquals("空白ファイルです", e.getMessage());
		}
    }
    
    /**
     * 異常終了（項目数不一致）
     * 
     */
    @Test
    public void testDealCsv_03_NG() {
    	try {
			service.registCsvToMySql(path+"testDealCsv_NG03.csv", 9);
		} catch (Exception e) {
			assertEquals("ヘッダ項目件数は正しくありません", e.getMessage());
		}
    }
}