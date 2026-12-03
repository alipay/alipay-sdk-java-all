package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-20 10:53:00
 */
public class DeployShift extends AlipayObject {

	private static final long serialVersionUID = 7243475811427681631L;

	/**
	 * null
	 */
	@ApiListField("shift_list")
	@ApiField("dtdeploy_shift")
	private List<DtdeployShift> shiftList;

	/**
	 * 技能组id
	 */
	@ApiField("skill_group_id")
	private String skillGroupId;

	public List<DtdeployShift> getShiftList() {
		return this.shiftList;
	}
	public void setShiftList(List<DtdeployShift> shiftList) {
		this.shiftList = shiftList;
	}

	public String getSkillGroupId() {
		return this.skillGroupId;
	}
	public void setSkillGroupId(String skillGroupId) {
		this.skillGroupId = skillGroupId;
	}

}
