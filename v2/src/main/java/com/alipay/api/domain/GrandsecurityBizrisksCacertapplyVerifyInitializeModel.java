package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * CA签约初始化核身流程
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:06:02
 */
public class GrandsecurityBizrisksCacertapplyVerifyInitializeModel extends AlipayObject {

	private static final long serialVersionUID = 8781974839987799834L;

	/**
	 * 业务唯一 ID，业务侧可传的标识业务的唯一流水号
	 */
	@ApiField("business_id")
	private String businessId;

	/**
	 * 扩展参数
	 */
	@ApiField("ext_params")
	private String extParams;

	/**
	 * 核身产品名称列表，不得为空；产品名称以双方约定为准；json格式的双层列表
	 */
	@ApiField("product_list")
	private String productList;

	/**
	 * 用户信息
	 */
	@ApiField("user")
	private CaCertApplyUser user;

	public String getBusinessId() {
		return this.businessId;
	}
	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}

	public String getExtParams() {
		return this.extParams;
	}
	public void setExtParams(String extParams) {
		this.extParams = extParams;
	}

	public String getProductList() {
		return this.productList;
	}
	public void setProductList(String productList) {
		this.productList = productList;
	}

	public CaCertApplyUser getUser() {
		return this.user;
	}
	public void setUser(CaCertApplyUser user) {
		this.user = user;
	}

}
