package com.alipay.api.response;

import java.util.Date;
import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.pe.entrust.entrylink.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-27 15:27:57
 */
public class ZhimaCreditPeEntrustEntrylinkCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 7153836352443486373L;

	/** 
	 * 是否准入
	 */
	@ApiField("admitted")
	private Boolean admitted;

	/** 
	 * 链接过期时间
	 */
	@ApiField("expire_time")
	private Date expireTime;

	/** 
	 * 微信端使用的完整受理台链接。
	 */
	@ApiField("wx_entry_url")
	private String wxEntryUrl;

	/** 
	 * 支付宝端使用的完整受理台链接。
	 */
	@ApiField("zfb_entry_url")
	private String zfbEntryUrl;

	public void setAdmitted(Boolean admitted) {
		this.admitted = admitted;
	}
	public Boolean getAdmitted( ) {
		return this.admitted;
	}

	public void setExpireTime(Date expireTime) {
		this.expireTime = expireTime;
	}
	public Date getExpireTime( ) {
		return this.expireTime;
	}

	public void setWxEntryUrl(String wxEntryUrl) {
		this.wxEntryUrl = wxEntryUrl;
	}
	public String getWxEntryUrl( ) {
		return this.wxEntryUrl;
	}

	public void setZfbEntryUrl(String zfbEntryUrl) {
		this.zfbEntryUrl = zfbEntryUrl;
	}
	public String getZfbEntryUrl( ) {
		return this.zfbEntryUrl;
	}

}
