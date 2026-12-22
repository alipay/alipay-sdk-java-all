package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 企业码付款码链接及吱口令生成开放接口
 *
 * @author auto create
 * @since 1.0, 2026-12-16 15:18:04
 */
public class AlipayCommerceEcPaycodeUrlsharecodeGenerateModel extends AlipayObject {

	private static final long serialVersionUID = 4282368655339154186L;

	/**
	 * 共同账户id
	 */
	@ApiField("account_id")
	private String accountId;

	/**
	 * 是否返回吱口令；true 返回，false 不返回，默认不返回
	 */
	@ApiField("create_share_code")
	private Boolean createShareCode;

	/**
	 * 因公付大字段
	 */
	@ApiField("enterprise_pay_info")
	private EcEnterprisePayInfo enterprisePayInfo;

	/**
	 * null
	 */
	@ApiListField("single_channel_index")
	@ApiField("string")
	private List<String> singleChannelIndex;

	public String getAccountId() {
		return this.accountId;
	}
	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public Boolean getCreateShareCode() {
		return this.createShareCode;
	}
	public void setCreateShareCode(Boolean createShareCode) {
		this.createShareCode = createShareCode;
	}

	public EcEnterprisePayInfo getEnterprisePayInfo() {
		return this.enterprisePayInfo;
	}
	public void setEnterprisePayInfo(EcEnterprisePayInfo enterprisePayInfo) {
		this.enterprisePayInfo = enterprisePayInfo;
	}

	public List<String> getSingleChannelIndex() {
		return this.singleChannelIndex;
	}
	public void setSingleChannelIndex(List<String> singleChannelIndex) {
		this.singleChannelIndex = singleChannelIndex;
	}

}
