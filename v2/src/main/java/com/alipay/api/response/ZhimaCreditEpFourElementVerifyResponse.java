package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.EpFourElementBasicInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.ep.four.element.verify response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-10 12:13:04
 */
public class ZhimaCreditEpFourElementVerifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 3224255726377788112L;

	/** 
	 * 核验一致的情况下返回企业部分照面信息
	 */
	@ApiField("basic_info")
	private EpFourElementBasicInfo basicInfo;

	/** 
	 * 法人证件号核验结果，0：不一致，1：一致，-1：无法核验，null：未触发核验
	 */
	@ApiField("cert_no_result")
	private String certNoResult;

	/** 
	 * 统一社会信用代码，和入参保持一致
	 */
	@ApiField("credit_code")
	private String creditCode;

	/** 
	 * 企业证件号核验结果，0：不一致，1：一致
	 */
	@ApiField("credit_code_result")
	private String creditCodeResult;

	/** 
	 * 查得标记true / false
	 */
	@ApiField("data_found")
	private Boolean dataFound;

	/** 
	 * 企业名称，和入参保持一致
	 */
	@ApiField("ent_name")
	private String entName;

	/** 
	 * 企业名称核验结果，0：不一致，1：一致，-1：无法核验
	 */
	@ApiField("ent_name_result")
	private String entNameResult;

	/** 
	 * 法人证件号，和入参保持一致
	 */
	@ApiField("fr_cert_no")
	private String frCertNo;

	/** 
	 * 法人姓名，和入参保持一致
	 */
	@ApiField("fr_name")
	private String frName;

	/** 
	 * 法人姓名核验结果，0：不一致，1：一致，null：未触发核验
	 */
	@ApiField("fr_name_result")
	private String frNameResult;

	/** 
	 * 注册号，和入参保持一致
	 */
	@ApiField("reg_no")
	private String regNo;

	/** 
	 * 0 人企不匹配；1 人企匹配；2 查无企业；3 法人证件号未在库内；4 企业二要素核验不通过
	 */
	@ApiField("result_code")
	private String resultCode;

	public void setBasicInfo(EpFourElementBasicInfo basicInfo) {
		this.basicInfo = basicInfo;
	}
	public EpFourElementBasicInfo getBasicInfo( ) {
		return this.basicInfo;
	}

	public void setCertNoResult(String certNoResult) {
		this.certNoResult = certNoResult;
	}
	public String getCertNoResult( ) {
		return this.certNoResult;
	}

	public void setCreditCode(String creditCode) {
		this.creditCode = creditCode;
	}
	public String getCreditCode( ) {
		return this.creditCode;
	}

	public void setCreditCodeResult(String creditCodeResult) {
		this.creditCodeResult = creditCodeResult;
	}
	public String getCreditCodeResult( ) {
		return this.creditCodeResult;
	}

	public void setDataFound(Boolean dataFound) {
		this.dataFound = dataFound;
	}
	public Boolean getDataFound( ) {
		return this.dataFound;
	}

	public void setEntName(String entName) {
		this.entName = entName;
	}
	public String getEntName( ) {
		return this.entName;
	}

	public void setEntNameResult(String entNameResult) {
		this.entNameResult = entNameResult;
	}
	public String getEntNameResult( ) {
		return this.entNameResult;
	}

	public void setFrCertNo(String frCertNo) {
		this.frCertNo = frCertNo;
	}
	public String getFrCertNo( ) {
		return this.frCertNo;
	}

	public void setFrName(String frName) {
		this.frName = frName;
	}
	public String getFrName( ) {
		return this.frName;
	}

	public void setFrNameResult(String frNameResult) {
		this.frNameResult = frNameResult;
	}
	public String getFrNameResult( ) {
		return this.frNameResult;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}
	public String getRegNo( ) {
		return this.regNo;
	}

	public void setResultCode(String resultCode) {
		this.resultCode = resultCode;
	}
	public String getResultCode( ) {
		return this.resultCode;
	}

}
