package com.cms.service.Deal;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cms.entity.Deal.DealBean;
import com.cms.form.Deal.DealForm;
import com.cms.mapper.Deal.DealMapper;
import com.exception.BusinessException;
import com.utils.CmsUtils;

/**
 * 社員情報取得サービス
 */

@Service

public class DealServiceImpl implements DealService {

	@Autowired
	DealMapper mapper;
	private int columnCount;
	private String csvFile;
	/**
	 * 売買CSVを行う
	 * 
	 * @param form 売買CSV取込画面フォーム
	 * @return 正常登録メッセージ
	 * @throws Exception 
	 */	
	@Override
	public String registCsvfile(DealForm form) throws Exception {
		//1.引数
		columnCount=Integer.valueOf(form.getColumnCount());
		csvFile=form.getCsvFile();
		File file=new File(csvFile);
		// 2.CSVファイルチェック
			checkFile(file);
	
		// 3.CSVファイル解析
			List<DealBean>analysisResult=analysisCSV(file);
			int registcount=mapper.insertAll(analysisResult);
		//4. レコード登録
			return String.valueOf(registcount);
		} 
	
	
	

	private List<DealBean> analysisCSV(File file) throws IOException {
		List<DealBean>result=new ArrayList<DealBean>();
		BufferedReader read=new BufferedReader(new FileReader(file));
		//ヘッダ取込
		String line=read.readLine();
		String[] headerColumns=line.split(",");
		if(headerColumns.length!=this.columnCount) {
			throw new BusinessException("ヘッダ項目件数は正しくありません");
		}
		if(!line.contains(",") && line.contains("\t")) {
			throw new BusinessException("CSVファイルではありません");
        }
		while(line!=null) {
			line=read.readLine();
			if(line==null) {
				break;
			}
		String[] detailItems=line.split(",");
			if(detailItems.length!=this.columnCount) {
				throw new BusinessException("明細データ項目件数は正しくありません");
		}
		DealBean bean=new DealBean();
		bean.setSalesId(detailItems[0]);
		bean.setSalesDay(CmsUtils.FormatToTimestame(detailItems[1]));
		bean.setStoreId(detailItems[2]);		
		bean.setGoodId(detailItems[3]);
		bean.setSalesCount(Integer.parseInt(detailItems[4]));
		bean.setRegistDay(CmsUtils.FormatToTimestame(detailItems[5]));
		bean.setUpdateDay(CmsUtils.FormatToTimestame(detailItems[6]));
		bean.setPrice(Integer.parseInt(detailItems[7]));
		bean.setAddresss(detailItems[8]);
		result.add(bean);
			}
		
		return result;
	}

	private void checkFile(File file) {
		if(!file.exists()) {
			throw new BusinessException("ファイルが指定されません");
		}
		if(file.length()==0) {
			throw new BusinessException("空白ファイルです");
		}
		
		}
	@Override
	public int registCsvToMySql(String csvPath, int columnCount) throws Exception {
	    // 1. 组装 DealForm
	    DealForm form = new DealForm();
	    form.setCsvFile(csvPath);
	    form.setColumnCount(String.valueOf(columnCount));

	    // 2. 调用已有的 registCsvfile
	    String result = registCsvfile(form);

	    // 3. 返回 int
	    return Integer.parseInt(result);
	}

		
		
		
		
		 
	}

	

	

