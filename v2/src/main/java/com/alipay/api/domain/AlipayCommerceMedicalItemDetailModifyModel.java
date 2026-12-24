package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 修改商详信息
 *
 * @author auto create
 * @since 1.0, 2026-12-22 14:13:06
 */
public class AlipayCommerceMedicalItemDetailModifyModel extends AlipayObject {

	private static final long serialVersionUID = 5141652237165882259L;

	/**
	 * null
	 */
	@ApiListField("item_detail_info_list")
	@ApiField("item_detail_info_param")
	private List<ItemDetailInfoParam> itemDetailInfoList;

	/**
	 * 门店编码
	 */
	@ApiField("store_code")
	private String storeCode;

	public List<ItemDetailInfoParam> getItemDetailInfoList() {
		return this.itemDetailInfoList;
	}
	public void setItemDetailInfoList(List<ItemDetailInfoParam> itemDetailInfoList) {
		this.itemDetailInfoList = itemDetailInfoList;
	}

	public String getStoreCode() {
		return this.storeCode;
	}
	public void setStoreCode(String storeCode) {
		this.storeCode = storeCode;
	}

}
