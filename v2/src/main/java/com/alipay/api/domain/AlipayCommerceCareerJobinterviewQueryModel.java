package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * AI面试-查询面试状态与结果
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:58:01
 */
public class AlipayCommerceCareerJobinterviewQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1566292515113189276L;

	/**
	 * 身份证ID。
平台面试订单号、商户业务流水号、身份证ID三选一传入。
	 */
	@ApiField("id_card")
	private String idCard;

	/**
	 * 平台面试订单号，由AI面试系统生成，与out_biz_no一对一关联。
平台面试订单号、商户业务流水号、身份证ID三选一传入。
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * 由商户系统提供，一场面试固定使用一个值。
平台面试订单号、商户业务流水号、身份证ID三选一传入。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 传入身份证ID时，可以同步进行面试记录过滤。
	 */
	@ApiField("room_id")
	private String roomId;

	public String getIdCard() {
		return this.idCard;
	}
	public void setIdCard(String idCard) {
		this.idCard = idCard;
	}

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getRoomId() {
		return this.roomId;
	}
	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}

}
