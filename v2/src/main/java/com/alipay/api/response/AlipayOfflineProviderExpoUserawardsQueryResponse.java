package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.VoucherNode;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.offline.provider.expo.userawards.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-11 18:38:00
 */
public class AlipayOfflineProviderExpoUserawardsQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8887662777478593476L;

	/** 
	 * null
	 */
	@ApiListField("voucher_list")
	@ApiField("voucher_node")
	private List<VoucherNode> voucherList;

	public void setVoucherList(List<VoucherNode> voucherList) {
		this.voucherList = voucherList;
	}
	public List<VoucherNode> getVoucherList( ) {
		return this.voucherList;
	}

}
