package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 变更实体
 *
 * @author auto create
 * @since 1.0, 2026-11-18 11:10:01
 */
public class ChangeBodyDTO extends AlipayObject {

	private static final long serialVersionUID = 4871982234228528349L;

	/**
	 * 咨询单id
	 */
	@ApiField("consult_order_id")
	private String consultOrderId;

	/**
	 * 变更事件类型枚举
	 */
	@ApiField("event_type")
	private String eventType;

	/**
	 * 主订单号，用来做在途判断
	 */
	@ApiField("main_order_id")
	private String mainOrderId;

	/**
	 * 车牌号
	 */
	@ApiField("new_car_no")
	private String newCarNo;

	/**
	 * 新的租车人信息
	 */
	@ApiField("new_car_renter")
	private InsOpenUserDTO newCarRenter;

	/**
	 * 车辆类型
	 */
	@ApiField("new_car_type")
	private String newCarType;

	/**
	 * 保单新的截止时间
	 */
	@ApiField("new_end_time")
	private Date newEndTime;

	/**
	 * 新的发动机号
	 */
	@ApiField("new_engine_number")
	private String newEngineNumber;

	/**
	 * 新的被保人
	 */
	@ApiField("new_insured")
	private InsOpenUserDTO newInsured;

	/**
	 * 新的订单信息
	 */
	@ApiField("new_order")
	private EcomOrderDTO newOrder;

	/**
	 * 座位数
	 */
	@ApiField("new_seat_num")
	private Long newSeatNum;

	/**
	 * 保单新的生效时间
	 */
	@ApiField("new_start_time")
	private Date newStartTime;

	/**
	 * 车辆品牌
	 */
	@ApiField("new_vehicle_brand")
	private String newVehicleBrand;

	/**
	 * 新的车架号
	 */
	@ApiField("new_vin")
	private String newVin;

	public String getConsultOrderId() {
		return this.consultOrderId;
	}
	public void setConsultOrderId(String consultOrderId) {
		this.consultOrderId = consultOrderId;
	}

	public String getEventType() {
		return this.eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getMainOrderId() {
		return this.mainOrderId;
	}
	public void setMainOrderId(String mainOrderId) {
		this.mainOrderId = mainOrderId;
	}

	public String getNewCarNo() {
		return this.newCarNo;
	}
	public void setNewCarNo(String newCarNo) {
		this.newCarNo = newCarNo;
	}

	public InsOpenUserDTO getNewCarRenter() {
		return this.newCarRenter;
	}
	public void setNewCarRenter(InsOpenUserDTO newCarRenter) {
		this.newCarRenter = newCarRenter;
	}

	public String getNewCarType() {
		return this.newCarType;
	}
	public void setNewCarType(String newCarType) {
		this.newCarType = newCarType;
	}

	public Date getNewEndTime() {
		return this.newEndTime;
	}
	public void setNewEndTime(Date newEndTime) {
		this.newEndTime = newEndTime;
	}

	public String getNewEngineNumber() {
		return this.newEngineNumber;
	}
	public void setNewEngineNumber(String newEngineNumber) {
		this.newEngineNumber = newEngineNumber;
	}

	public InsOpenUserDTO getNewInsured() {
		return this.newInsured;
	}
	public void setNewInsured(InsOpenUserDTO newInsured) {
		this.newInsured = newInsured;
	}

	public EcomOrderDTO getNewOrder() {
		return this.newOrder;
	}
	public void setNewOrder(EcomOrderDTO newOrder) {
		this.newOrder = newOrder;
	}

	public Long getNewSeatNum() {
		return this.newSeatNum;
	}
	public void setNewSeatNum(Long newSeatNum) {
		this.newSeatNum = newSeatNum;
	}

	public Date getNewStartTime() {
		return this.newStartTime;
	}
	public void setNewStartTime(Date newStartTime) {
		this.newStartTime = newStartTime;
	}

	public String getNewVehicleBrand() {
		return this.newVehicleBrand;
	}
	public void setNewVehicleBrand(String newVehicleBrand) {
		this.newVehicleBrand = newVehicleBrand;
	}

	public String getNewVin() {
		return this.newVin;
	}
	public void setNewVin(String newVin) {
		this.newVin = newVin;
	}

}
