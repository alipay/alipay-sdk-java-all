package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.data.dataservice.adbrand.clue.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-25 16:38:03
 */
public class AlipayDataDataserviceAdbrandClueQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7874676344167275261L;

	/** 
	 * 密文
	 */
	@ApiField("cipher_data")
	private String cipherData;

	/** 
	 * 加密标识
	 */
	@ApiField("encrypt_key_id")
	private String encryptKeyId;

	/** 
	 * 页数
	 */
	@ApiField("page_no")
	private String pageNo;

	/** 
	 * 页大小，单位：条
	 */
	@ApiField("page_size")
	private String pageSize;

	/** 
	 * 总数
	 */
	@ApiField("total")
	private String total;

	public void setCipherData(String cipherData) {
		this.cipherData = cipherData;
	}
	public String getCipherData( ) {
		return this.cipherData;
	}

	public void setEncryptKeyId(String encryptKeyId) {
		this.encryptKeyId = encryptKeyId;
	}
	public String getEncryptKeyId( ) {
		return this.encryptKeyId;
	}

	public void setPageNo(String pageNo) {
		this.pageNo = pageNo;
	}
	public String getPageNo( ) {
		return this.pageNo;
	}

	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}
	public String getPageSize( ) {
		return this.pageSize;
	}

	public void setTotal(String total) {
		this.total = total;
	}
	public String getTotal( ) {
		return this.total;
	}

}
