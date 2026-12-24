package com.alipay.api.domain;

import java.util.Date;
import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 订单列表查询
 *
 * @author auto create
 * @since 1.0, 2026-12-17 15:44:50
 */
public class AlipayEbppIndustryCareertrainingOrderBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 7437695262657211694L;

	/**
	 * 课程名称，模糊匹配
	 */
	@ApiField("course_name")
	private String courseName;

	/**
	 * 取消时间止，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_cancel_end")
	private Date gmtCancelEnd;

	/**
	 * 取消时间起，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_cancel_start")
	private Date gmtCancelStart;

	/**
	 * 过期时间止，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_expire_end")
	private Date gmtExpireEnd;

	/**
	 * 过期时间起，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_expire_start")
	private Date gmtExpireStart;

	/**
	 * 下单时间止，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_order_create_end")
	private Date gmtOrderCreateEnd;

	/**
	 * 下单时间起，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_order_create_start")
	private Date gmtOrderCreateStart;

	/**
	 * 支付时间止，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_pay_end")
	private Date gmtPayEnd;

	/**
	 * 支付时间起，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_pay_start")
	private Date gmtPayStart;

	/**
	 * 退款时间止，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_refund_end")
	private Date gmtRefundEnd;

	/**
	 * 退款时间起，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_refund_start")
	private Date gmtRefundStart;

	/**
	 * 业务订单号
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * null
	 */
	@ApiListField("order_status_list")
	@ApiField("string")
	private List<String> orderStatusList;

	/**
	 * 页码
	 */
	@ApiField("page_num")
	private Long pageNum;

	/**
	 * 每页条数
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 支付宝订单号
	 */
	@ApiField("trade_no")
	private String tradeNo;

	/**
	 * 客户手机号，精确匹配
	 */
	@ApiField("user_phone")
	private String userPhone;

	public String getCourseName() {
		return this.courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public Date getGmtCancelEnd() {
		return this.gmtCancelEnd;
	}
	public void setGmtCancelEnd(Date gmtCancelEnd) {
		this.gmtCancelEnd = gmtCancelEnd;
	}

	public Date getGmtCancelStart() {
		return this.gmtCancelStart;
	}
	public void setGmtCancelStart(Date gmtCancelStart) {
		this.gmtCancelStart = gmtCancelStart;
	}

	public Date getGmtExpireEnd() {
		return this.gmtExpireEnd;
	}
	public void setGmtExpireEnd(Date gmtExpireEnd) {
		this.gmtExpireEnd = gmtExpireEnd;
	}

	public Date getGmtExpireStart() {
		return this.gmtExpireStart;
	}
	public void setGmtExpireStart(Date gmtExpireStart) {
		this.gmtExpireStart = gmtExpireStart;
	}

	public Date getGmtOrderCreateEnd() {
		return this.gmtOrderCreateEnd;
	}
	public void setGmtOrderCreateEnd(Date gmtOrderCreateEnd) {
		this.gmtOrderCreateEnd = gmtOrderCreateEnd;
	}

	public Date getGmtOrderCreateStart() {
		return this.gmtOrderCreateStart;
	}
	public void setGmtOrderCreateStart(Date gmtOrderCreateStart) {
		this.gmtOrderCreateStart = gmtOrderCreateStart;
	}

	public Date getGmtPayEnd() {
		return this.gmtPayEnd;
	}
	public void setGmtPayEnd(Date gmtPayEnd) {
		this.gmtPayEnd = gmtPayEnd;
	}

	public Date getGmtPayStart() {
		return this.gmtPayStart;
	}
	public void setGmtPayStart(Date gmtPayStart) {
		this.gmtPayStart = gmtPayStart;
	}

	public Date getGmtRefundEnd() {
		return this.gmtRefundEnd;
	}
	public void setGmtRefundEnd(Date gmtRefundEnd) {
		this.gmtRefundEnd = gmtRefundEnd;
	}

	public Date getGmtRefundStart() {
		return this.gmtRefundStart;
	}
	public void setGmtRefundStart(Date gmtRefundStart) {
		this.gmtRefundStart = gmtRefundStart;
	}

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public List<String> getOrderStatusList() {
		return this.orderStatusList;
	}
	public void setOrderStatusList(List<String> orderStatusList) {
		this.orderStatusList = orderStatusList;
	}

	public Long getPageNum() {
		return this.pageNum;
	}
	public void setPageNum(Long pageNum) {
		this.pageNum = pageNum;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

	public String getUserPhone() {
		return this.userPhone;
	}
	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}

}
