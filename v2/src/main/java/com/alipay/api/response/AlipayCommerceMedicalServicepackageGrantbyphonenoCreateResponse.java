package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.UniqueBizInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.servicepackage.grantbyphoneno.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-15 11:33:03
 */
public class AlipayCommerceMedicalServicepackageGrantbyphonenoCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 3661934594175347665L;

	/** 
	 * 支付宝用户的唯一ID
	 */
	@ApiField("open_id")
	private String openId;

	/** 
	 * 外部唯一单号
	 */
	@ApiField("out_unique_biz_no")
	private String outUniqueBizNo;

	/** 
	 * null
	 */
	@ApiListField("sub_unique_biz_info_list")
	@ApiField("unique_biz_info")
	private List<UniqueBizInfo> subUniqueBizInfoList;

	/** 
	 * 业务唯一单号
	 */
	@ApiField("unique_biz_no")
	private String uniqueBizNo;

	/** 
	 * 支付宝用户的userId
	 */
	@ApiField("user_id")
	private String userId;

	public void setOpenId(String openId) {
		this.openId = openId;
	}
	public String getOpenId( ) {
		return this.openId;
	}

	public void setOutUniqueBizNo(String outUniqueBizNo) {
		this.outUniqueBizNo = outUniqueBizNo;
	}
	public String getOutUniqueBizNo( ) {
		return this.outUniqueBizNo;
	}

	public void setSubUniqueBizInfoList(List<UniqueBizInfo> subUniqueBizInfoList) {
		this.subUniqueBizInfoList = subUniqueBizInfoList;
	}
	public List<UniqueBizInfo> getSubUniqueBizInfoList( ) {
		return this.subUniqueBizInfoList;
	}

	public void setUniqueBizNo(String uniqueBizNo) {
		this.uniqueBizNo = uniqueBizNo;
	}
	public String getUniqueBizNo( ) {
		return this.uniqueBizNo;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getUserId( ) {
		return this.userId;
	}

}
