package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.TopUpVoucherInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.acommunication.voucher.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-10 11:48:05
 */
public class AlipayCommerceAcommunicationVoucherQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3143635834199237421L;

	/** 
	 * null
	 */
	@ApiListField("voucher_list")
	@ApiField("top_up_voucher_info")
	private List<TopUpVoucherInfo> voucherList;

	public void setVoucherList(List<TopUpVoucherInfo> voucherList) {
		this.voucherList = voucherList;
	}
	public List<TopUpVoucherInfo> getVoucherList( ) {
		return this.voucherList;
	}

}
