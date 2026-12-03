package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 查询排班信息
 *
 * @author auto create
 * @since 1.0, 2026-11-20 10:53:00
 */
public class DatadigitalAicsDtdeployShiftQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1636416868362149826L;

	/**
	 * 结束日期事件戳
	 */
	@ApiField("end_time")
	private String endTime;

	/**
	 * null
	 */
	@ApiListField("skill_group_ids")
	@ApiField("string")
	private List<String> skillGroupIds;

	/**
	 * 开始日期事件戳
	 */
	@ApiField("start_time")
	private String startTime;

	/**
	 * 租户id
	 */
	@ApiField("tnt_inst_id")
	private String tntInstId;

	public String getEndTime() {
		return this.endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public List<String> getSkillGroupIds() {
		return this.skillGroupIds;
	}
	public void setSkillGroupIds(List<String> skillGroupIds) {
		this.skillGroupIds = skillGroupIds;
	}

	public String getStartTime() {
		return this.startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getTntInstId() {
		return this.tntInstId;
	}
	public void setTntInstId(String tntInstId) {
		this.tntInstId = tntInstId;
	}

}
