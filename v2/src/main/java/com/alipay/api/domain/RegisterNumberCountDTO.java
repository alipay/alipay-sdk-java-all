package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 号源统计
 *
 * @author auto create
 * @since 1.0, 2026-11-30 15:44:21
 */
public class RegisterNumberCountDTO extends AlipayObject {

	private static final long serialVersionUID = 3554757933351377875L;

	/**
	 * 加班号文案描述
	 */
	@ApiField("add_number_desc")
	private String addNumberDesc;

	/**
	 * 加号标识，
0：不可加号
1：可加号
	 */
	@ApiField("add_number_flag")
	private String addNumberFlag;

	/**
	 * 加班号json
	 */
	@ApiField("add_number_json")
	private String addNumberJson;

	/**
	 * agent是否支持一句话挂号
	 */
	@ApiField("agent_support_yjh_flag")
	private Boolean agentSupportYjhFlag;

	/**
	 * 剩余数量
	 */
	@ApiField("available_num")
	private String availableNum;

	/**
	 * afAppNumberDialog : 阿福专享号源弹窗
defaultDialog: 默认加班号引流弹窗
	 */
	@ApiField("card_type")
	private String cardType;

	/**
	 * 是否需要校验支付宝绑定标识，仅当 jumpIsvPageFlag = true 时有值 取 isvconf 表扩展字段( ext_info JSON ) 中 checkAlipayBindFlag 配置决定 true: 需要校验 false: 不需要校验 未配置默认 true
	 */
	@ApiField("check_alipay_bind_flag")
	private Boolean checkAlipayBindFlag;

	/**
	 * 平台科室id
	 */
	@ApiField("department_id")
	private String departmentId;

	/**
	 * 平台科室名称
	 */
	@ApiField("department_name")
	private String departmentName;

	/**
	 * 号源列表跳转链接
	 */
	@ApiField("detail_url")
	private String detailUrl;

	/**
	 * 平台医生id
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/**
	 * 挂号费用，单元：元
	 */
	@ApiField("fee")
	private String fee;

	/**
	 * 医院名称
	 */
	@ApiField("hos_name")
	private String hosName;

	/**
	 * 平台医院id
	 */
	@ApiField("hospital_id")
	private String hospitalId;

	/**
	 * 服务商编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 跳转新跳转标识
	 */
	@ApiField("jump_confirm_page_flag")
	private Boolean jumpConfirmPageFlag;

	/**
	 * 若numberDetailFlag为true, 优先展示号源明细页，反之，根据是否跳转isv页面标识 true: 需要跳转 false: 不需要跳转
	 */
	@ApiField("jump_isv_page_flag")
	private Boolean jumpIsvPageFlag;

	/**
	 * 主院区行业医院id
	 */
	@ApiField("main_hos_unicode")
	private String mainHosUnicode;

	/**
	 * 是否有号源明细标识， true: 有 false: 没有
	 */
	@ApiField("number_detail_flag")
	private Boolean numberDetailFlag;

	/**
	 * 号源id集合
	 */
	@ApiListField("number_ids")
	@ApiField("string")
	private List<String> numberIds;

	/**
	 * 放号时间 格式：2.28 15:00
	 */
	@ApiField("number_open_time")
	private String numberOpenTime;

	/**
	 * 号源序号集合
	 */
	@ApiListField("number_seq_nos")
	@ApiField("string")
	private List<String> numberSeqNos;

	/**
	 * 号源预约状态
1：有号
2: 已约满
3: 停诊
4: 等待放号
	 */
	@ApiField("number_status")
	private String numberStatus;

	/**
	 * 加班号：由DRM配置，"申请加号"/"精准预约" 普通号：展示"余availableNum"
	 */
	@ApiField("number_status_desc")
	private String numberStatusDesc;

	/**
	 * 号源排班标签描述
	 */
	@ApiField("number_tag_desc")
	private String numberTagDesc;

	/**
	 * 时间段，上午/下午/中午/夜间
	 */
	@ApiField("period")
	private String period;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 币种符号
	 */
	@ApiField("pre_unit")
	private String preUnit;

	/**
	 * 返回true标记isv配置了公告，需要前端查询公告内容展示出来
	 */
	@ApiField("query_notice")
	private Boolean queryNotice;

	/**
	 * 挂号日期
	 */
	@ApiField("register_date")
	private String registerDate;

	/**
	 * 挂号费用描述 普通号：金额合法返回"?金额"，金额为0或到院为准返回"到院为准"
	 */
	@ApiField("register_fee_desc")
	private String registerFeeDesc;

	/**
	 * 排班id
	 */
	@ApiField("register_id")
	private String registerId;

	/**
	 * 就诊时间（可预约时间段）08:30-09:30 或者 08:30
	 */
	@ApiField("register_time")
	private String registerTime;

	/**
	 * 号源排班标签描述
	 */
	@ApiField("schedule_tag_desc")
	private String scheduleTagDesc;

	/**
	 * 分院区行业医院id
	 */
	@ApiField("sub_hos_unicode")
	private String subHosUnicode;

	/**
	 * 费用后缀
	 */
	@ApiField("unit")
	private String unit;

	/**
	 * 初复诊类型 INITIAL_VISIT：初诊 FOLLOW_UP：复诊 INITIAL_AND_FOLLOW_UP：初诊/ 复诊
	 */
	@ApiField("visit_type")
	private String visitType;

	/**
	 * 初复诊类型描述
	 */
	@ApiField("visit_type_desc")
	private String visitTypeDesc;

	public String getAddNumberDesc() {
		return this.addNumberDesc;
	}
	public void setAddNumberDesc(String addNumberDesc) {
		this.addNumberDesc = addNumberDesc;
	}

	public String getAddNumberFlag() {
		return this.addNumberFlag;
	}
	public void setAddNumberFlag(String addNumberFlag) {
		this.addNumberFlag = addNumberFlag;
	}

	public String getAddNumberJson() {
		return this.addNumberJson;
	}
	public void setAddNumberJson(String addNumberJson) {
		this.addNumberJson = addNumberJson;
	}

	public Boolean getAgentSupportYjhFlag() {
		return this.agentSupportYjhFlag;
	}
	public void setAgentSupportYjhFlag(Boolean agentSupportYjhFlag) {
		this.agentSupportYjhFlag = agentSupportYjhFlag;
	}

	public String getAvailableNum() {
		return this.availableNum;
	}
	public void setAvailableNum(String availableNum) {
		this.availableNum = availableNum;
	}

	public String getCardType() {
		return this.cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public Boolean getCheckAlipayBindFlag() {
		return this.checkAlipayBindFlag;
	}
	public void setCheckAlipayBindFlag(Boolean checkAlipayBindFlag) {
		this.checkAlipayBindFlag = checkAlipayBindFlag;
	}

	public String getDepartmentId() {
		return this.departmentId;
	}
	public void setDepartmentId(String departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return this.departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getDetailUrl() {
		return this.detailUrl;
	}
	public void setDetailUrl(String detailUrl) {
		this.detailUrl = detailUrl;
	}

	public String getDoctorId() {
		return this.doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getFee() {
		return this.fee;
	}
	public void setFee(String fee) {
		this.fee = fee;
	}

	public String getHosName() {
		return this.hosName;
	}
	public void setHosName(String hosName) {
		this.hosName = hosName;
	}

	public String getHospitalId() {
		return this.hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public Boolean getJumpConfirmPageFlag() {
		return this.jumpConfirmPageFlag;
	}
	public void setJumpConfirmPageFlag(Boolean jumpConfirmPageFlag) {
		this.jumpConfirmPageFlag = jumpConfirmPageFlag;
	}

	public Boolean getJumpIsvPageFlag() {
		return this.jumpIsvPageFlag;
	}
	public void setJumpIsvPageFlag(Boolean jumpIsvPageFlag) {
		this.jumpIsvPageFlag = jumpIsvPageFlag;
	}

	public String getMainHosUnicode() {
		return this.mainHosUnicode;
	}
	public void setMainHosUnicode(String mainHosUnicode) {
		this.mainHosUnicode = mainHosUnicode;
	}

	public Boolean getNumberDetailFlag() {
		return this.numberDetailFlag;
	}
	public void setNumberDetailFlag(Boolean numberDetailFlag) {
		this.numberDetailFlag = numberDetailFlag;
	}

	public List<String> getNumberIds() {
		return this.numberIds;
	}
	public void setNumberIds(List<String> numberIds) {
		this.numberIds = numberIds;
	}

	public String getNumberOpenTime() {
		return this.numberOpenTime;
	}
	public void setNumberOpenTime(String numberOpenTime) {
		this.numberOpenTime = numberOpenTime;
	}

	public List<String> getNumberSeqNos() {
		return this.numberSeqNos;
	}
	public void setNumberSeqNos(List<String> numberSeqNos) {
		this.numberSeqNos = numberSeqNos;
	}

	public String getNumberStatus() {
		return this.numberStatus;
	}
	public void setNumberStatus(String numberStatus) {
		this.numberStatus = numberStatus;
	}

	public String getNumberStatusDesc() {
		return this.numberStatusDesc;
	}
	public void setNumberStatusDesc(String numberStatusDesc) {
		this.numberStatusDesc = numberStatusDesc;
	}

	public String getNumberTagDesc() {
		return this.numberTagDesc;
	}
	public void setNumberTagDesc(String numberTagDesc) {
		this.numberTagDesc = numberTagDesc;
	}

	public String getPeriod() {
		return this.period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getPreUnit() {
		return this.preUnit;
	}
	public void setPreUnit(String preUnit) {
		this.preUnit = preUnit;
	}

	public Boolean getQueryNotice() {
		return this.queryNotice;
	}
	public void setQueryNotice(Boolean queryNotice) {
		this.queryNotice = queryNotice;
	}

	public String getRegisterDate() {
		return this.registerDate;
	}
	public void setRegisterDate(String registerDate) {
		this.registerDate = registerDate;
	}

	public String getRegisterFeeDesc() {
		return this.registerFeeDesc;
	}
	public void setRegisterFeeDesc(String registerFeeDesc) {
		this.registerFeeDesc = registerFeeDesc;
	}

	public String getRegisterId() {
		return this.registerId;
	}
	public void setRegisterId(String registerId) {
		this.registerId = registerId;
	}

	public String getRegisterTime() {
		return this.registerTime;
	}
	public void setRegisterTime(String registerTime) {
		this.registerTime = registerTime;
	}

	public String getScheduleTagDesc() {
		return this.scheduleTagDesc;
	}
	public void setScheduleTagDesc(String scheduleTagDesc) {
		this.scheduleTagDesc = scheduleTagDesc;
	}

	public String getSubHosUnicode() {
		return this.subHosUnicode;
	}
	public void setSubHosUnicode(String subHosUnicode) {
		this.subHosUnicode = subHosUnicode;
	}

	public String getUnit() {
		return this.unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getVisitType() {
		return this.visitType;
	}
	public void setVisitType(String visitType) {
		this.visitType = visitType;
	}

	public String getVisitTypeDesc() {
		return this.visitTypeDesc;
	}
	public void setVisitTypeDesc(String visitTypeDesc) {
		this.visitTypeDesc = visitTypeDesc;
	}

}
