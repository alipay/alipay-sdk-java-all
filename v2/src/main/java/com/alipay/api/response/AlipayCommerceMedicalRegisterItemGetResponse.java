package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.RegisterItemInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.item.get response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:53
 */
public class AlipayCommerceMedicalRegisterItemGetResponse extends AlipayResponse {

	private static final long serialVersionUID = 5234284355998237128L;

	/** 
	 * null
	 */
	@ApiListField("item_list")
	@ApiField("register_item_info")
	private List<RegisterItemInfo> itemList;

	public void setItemList(List<RegisterItemInfo> itemList) {
		this.itemList = itemList;
	}
	public List<RegisterItemInfo> getItemList( ) {
		return this.itemList;
	}

}
