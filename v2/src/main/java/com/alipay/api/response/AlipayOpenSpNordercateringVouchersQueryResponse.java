package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.VoucherView;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.nordercatering.vouchers.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-03 20:32:57
 */
public class AlipayOpenSpNordercateringVouchersQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6628729772414145561L;

	/** 
	 * null
	 */
	@ApiListField("vouchers")
	@ApiField("voucher_view")
	private List<VoucherView> vouchers;

	public void setVouchers(List<VoucherView> vouchers) {
		this.vouchers = vouchers;
	}
	public List<VoucherView> getVouchers( ) {
		return this.vouchers;
	}

}
