package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.nordermaterialsapply.materialsrecord.bind response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 13:53:06
 */
public class AlipayOpenSpNordermaterialsapplyMaterialsrecordBindResponse extends AlipayResponse {

	private static final long serialVersionUID = 2694681826811792456L;

	/** 
	 * 唯一标识一个门店的新ID，如果换绑成功后会返回
	 */
	@ApiField("new_shop_biz_id")
	private String newShopBizId;

	public void setNewShopBizId(String newShopBizId) {
		this.newShopBizId = newShopBizId;
	}
	public String getNewShopBizId( ) {
		return this.newShopBizId;
	}

}
