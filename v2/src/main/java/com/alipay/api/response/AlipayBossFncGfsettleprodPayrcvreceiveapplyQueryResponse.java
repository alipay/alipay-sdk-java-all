package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.PayrcvReceiveApplyPageOpenApiDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.boss.fnc.gfsettleprod.payrcvreceiveapply.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 14:27:53
 */
public class AlipayBossFncGfsettleprodPayrcvreceiveapplyQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7849512373157754248L;

	/** 
	 * 收款申请单分页信息
	 */
	@ApiField("result_set")
	private PayrcvReceiveApplyPageOpenApiDTO resultSet;

	public void setResultSet(PayrcvReceiveApplyPageOpenApiDTO resultSet) {
		this.resultSet = resultSet;
	}
	public PayrcvReceiveApplyPageOpenApiDTO getResultSet( ) {
		return this.resultSet;
	}

}
