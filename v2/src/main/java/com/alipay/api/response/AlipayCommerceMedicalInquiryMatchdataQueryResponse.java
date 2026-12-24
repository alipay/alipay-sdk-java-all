package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.MatchData;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.inquiry.matchdata.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-10 19:18:07
 */
public class AlipayCommerceMedicalInquiryMatchdataQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4322298632396982548L;

	/** 
	 * 数据类型
	 */
	@ApiField("data_type")
	private String dataType;

	/** 
	 * null
	 */
	@ApiListField("match_data_list")
	@ApiField("match_data")
	private List<MatchData> matchDataList;

	public void setDataType(String dataType) {
		this.dataType = dataType;
	}
	public String getDataType( ) {
		return this.dataType;
	}

	public void setMatchDataList(List<MatchData> matchDataList) {
		this.matchDataList = matchDataList;
	}
	public List<MatchData> getMatchDataList( ) {
		return this.matchDataList;
	}

}
