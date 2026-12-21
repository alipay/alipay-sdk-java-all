package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 好大夫im用户在线状态查询
 *
 * @author auto create
 * @since 1.0, 2026-12-08 10:18:00
 */
public class AlipayCommerceMedicalHaodfimOnlinestatusQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5514912377934536835L;

	/**
	 * 好大夫账号id
	 */
	@ApiField("hdf_account_id")
	private String hdfAccountId;

	/**
	 * IM流的source
	 */
	@ApiField("im_source")
	private String imSource;

	public String getHdfAccountId() {
		return this.hdfAccountId;
	}
	public void setHdfAccountId(String hdfAccountId) {
		this.hdfAccountId = hdfAccountId;
	}

	public String getImSource() {
		return this.imSource;
	}
	public void setImSource(String imSource) {
		this.imSource = imSource;
	}

}
