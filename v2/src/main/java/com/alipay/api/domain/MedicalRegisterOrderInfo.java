package com.alipay.api.domain;

import java.util.Date;
import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 就诊信息
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:51
 */
public class MedicalRegisterOrderInfo extends AlipayObject {

	private static final long serialVersionUID = 4458446492441397163L;

	/**
	 * 医院地址
	 */
	@ApiField("address")
	private String address;

	/**
	 * 机构智能体id
	 */
	@ApiField("agent_id")
	private String agentId;

	/**
	 * 业务类型
	 */
	@ApiField("buss_type")
	private String bussType;

	/**
	 * null
	 */
	@ApiListField("button_list")
	@ApiField("medical_register_button_info")
	private List<MedicalRegisterButtonInfo> buttonList;

	/**
	 * 院区名称
	 */
	@ApiField("campus_name")
	private String campusName;

	/**
	 * 取消原因
	 */
	@ApiField("cancel_reason")
	private String cancelReason;

	/**
	 * 取消时间
	 */
	@ApiField("cancel_time")
	private String cancelTime;

	/**
	 * 挂号业务渠道标识，来自创建订单时的渠道配置。系统已有渠道超过十种，并支持SINGLE_HOS_前缀的各医院接入渠道，不限定为小范围封闭枚举。
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 订单创建时间，格式 yyyy-MM-dd HH:mm:ss。
	 */
	@ApiField("create_time")
	private Date createTime;

	/**
	 * 就诊日期
	 */
	@ApiField("date")
	private String date;

	/**
	 * 平台科室ID
	 */
	@ApiField("department_id")
	private String departmentId;

	/**
	 * 医院行政科室名称
	 */
	@ApiField("department_name")
	private String departmentName;

	/**
	 * 疾病描述
	 */
	@ApiField("disease_description")
	private String diseaseDescription;

	/**
	 * null
	 */
	@ApiListField("disease_image_item_list")
	@ApiField("string")
	private List<String> diseaseImageItemList;

	/**
	 * 所患疾病
	 */
	@ApiField("disease_name")
	private String diseaseName;

	/**
	 * 外部医生id
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/**
	 * 内部医生id
	 */
	@ApiField("doctor_inner_id")
	private String doctorInnerId;

	/**
	 * 医生头像
	 */
	@ApiField("doctor_logo")
	private String doctorLogo;

	/**
	 * 医生姓名
	 */
	@ApiField("doctor_name")
	private String doctorName;

	/**
	 * 医生职称展示文本，来源于医生基础资料或服务商快照；供展示，不是固定编码或封闭取值集合。
	 */
	@ApiField("doctor_title")
	private String doctorTitle;

	/**
	 * 扩展信息的JSON序列化字符串。原代码字段extInfo为JSONObject，当前平台固定类型规范不支持自由键值对象，接入时需将该字段显式序列化为JSON字符串；内容保留任意嵌套JSON。
	 */
	@ApiField("ext_info")
	private String extInfo;

	/**
	 * 是否首次找医生看诊
	 */
	@ApiField("first_visit_with_doctor")
	private Boolean firstVisitWithDoctor;

	/**
	 * 提示语
	 */
	@ApiField("hint_message")
	private String hintMessage;

	/**
	 * 医院机构编码
	 */
	@ApiField("hos_institution_code")
	private String hosInstitutionCode;

	/**
	 * 医院等级展示文本，由医院基础资料或快照填充，供页面展示；不是本接口限定的封闭编码集合。
	 */
	@ApiField("hospital_grade")
	private String hospitalGrade;

	/**
	 * 平台医院ID
	 */
	@ApiField("hospital_id")
	private String hospitalId;

	/**
	 * 医院logo
	 */
	@ApiField("hospital_logo")
	private String hospitalLogo;

	/**
	 * 医院原始名称
	 */
	@ApiField("hospital_name")
	private String hospitalName;

	/**
	 * 医院电话（可空，数据可能不准确）
	 */
	@ApiField("hospital_tel_number")
	private String hospitalTelNumber;

	/**
	 * 行业医院编码
	 */
	@ApiField("hospital_uniq_code")
	private String hospitalUniqCode;

	/**
	 * ISV编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 跳转链接
	 */
	@ApiField("isv_display_first_page_url")
	private String isvDisplayFirstPageUrl;

	/**
	 * 展示logo
	 */
	@ApiField("isv_display_logo")
	private String isvDisplayLogo;

	/**
	 * 服务商名称
	 */
	@ApiField("isv_display_name")
	private String isvDisplayName;

	/**
	 * ISV名称
	 */
	@ApiField("isv_name")
	private String isvName;

	/**
	 * 跳转三方ISV回流的订单，使用该字段用于跳转至三方ISV的订单详情页
	 */
	@ApiField("jump_url")
	private String jumpUrl;

	/**
	 * 主用户在当前应用下的OpenID，由平台将内部main_user_id映射得到，业务系统仍返回main_user_id。
	 */
	@ApiField("main_open_id")
	private String mainOpenId;

	/**
	 * 主用户支付宝UID，供域内业务系统使用，平台按main_open_id映射规则转换为应用下的OpenID。
	 */
	@ApiField("main_user_id")
	private String mainUserId;

	/**
	 * 新对C展示订单状态；取值以平台枚举属性中列出的代码为准。
	 */
	@ApiField("new_order_status")
	private String newOrderStatus;

	/**
	 * 新对C展示订单状态描述
	 */
	@ApiField("new_order_status_desc")
	private String newOrderStatusDesc;

	/**
	 * 号源序号
	 */
	@ApiField("number_seq_no")
	private String numberSeqNo;

	/**
	 * 订单详情H5跳转链接
	 */
	@ApiField("order_detail_url")
	private String orderDetailUrl;

	/**
	 * 订单id
	 */
	@ApiField("order_id")
	private String orderId;

	/**
	 * 订单状态；取值以平台枚举属性中列出的代码为准。
	 */
	@ApiField("order_status")
	private String orderStatus;

	/**
	 * 外部订单id
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/**
	 * 就诊人id
	 */
	@ApiField("patient_id")
	private String patientId;

	/**
	 * 就诊人姓名
	 */
	@ApiField("patient_name")
	private String patientName;

	/**
	 * 支付方式；取值以平台枚举属性中列出的代码为准。
	 */
	@ApiField("pay_type")
	private String payType;

	/**
	 * 就诊时间段
	 */
	@ApiField("period")
	private String period;

	/**
	 * 取号截止时间
	 */
	@ApiField("pickup_end_time")
	private String pickupEndTime;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 就诊日期
	 */
	@ApiField("register_date")
	private String registerDate;

	/**
	 * 评价情况
	 */
	@ApiField("register_evaluate")
	private String registerEvaluate;

	/**
	 * 挂号费用，数值时单位为人民币元；未明确金额或金额非正数时可返回到院为准等展示文案，此时unit为空。
	 */
	@ApiField("register_fee")
	private String registerFee;

	/**
	 * 就诊提示（挂号规则命中时拼接展示） 格式：多个规则按小标题分隔，如： 1.displayTitle：displayText 2.displayTitle：displayText
	 */
	@ApiField("register_hint_msg")
	private String registerHintMsg;

	/**
	 * 挂号订单就诊详细地址
	 */
	@ApiField("register_hos_detail_loc")
	private String registerHosDetailLoc;

	/**
	 * 就诊条形码
	 */
	@ApiField("register_line_number")
	private String registerLineNumber;

	/**
	 * 凭证号
	 */
	@ApiField("register_ticket")
	private String registerTicket;

	/**
	 * 就诊时间
	 */
	@ApiField("register_time")
	private String registerTime;

	/**
	 * 挂号类型；取值以平台枚举属性中列出的代码为准。
	 */
	@ApiField("register_type")
	private String registerType;

	/**
	 * 挂号类型描述
	 */
	@ApiField("register_type_desc")
	private String registerTypeDesc;

	/**
	 * 门诊险领取状态（门诊险）：1-是（已领取门诊险，可报销挂号费），0-否（可领取门诊险）
	 */
	@ApiField("reimburse_claim_status")
	private String reimburseClaimStatus;

	/**
	 * 报销标题文案（门诊险）
	 */
	@ApiField("reimburse_text")
	private String reimburseText;

	/**
	 * 报销跳转链接（门诊险）
	 */
	@ApiField("reimburse_url")
	private String reimburseUrl;

	/**
	 * 场景编码
	 */
	@ApiField("scene_code")
	private String sceneCode;

	/**
	 * scm埋点
	 */
	@ApiField("scm_info")
	private String scmInfo;

	/**
	 * 订单状态描述/原因
	 */
	@ApiField("status_reason")
	private String statusReason;

	/**
	 * 是否支持退款 true: 展示申请退款入口 false: 不展示
	 */
	@ApiField("support_refund")
	private Boolean supportRefund;

	/**
	 * null
	 */
	@ApiListField("tags")
	@ApiField("string")
	private List<String> tags;

	/**
	 * 就医攻略
	 */
	@ApiField("treat_tips")
	private TreatTips treatTips;

	/**
	 * 挂号费用的金额单位：人民币元。费用为到院为准等非明确金额文案时可不返回；原代码在此场景返回的空字符串需由OpenAPI适配层省略该字段。
	 */
	@ApiField("unit")
	private String unit;

	/**
	 * 行业标准科室id
	 */
	@ApiField("univ_department_id")
	private String univDepartmentId;

	/**
	 * 订单更新时间
	 */
	@ApiField("update_time")
	private Date updateTime;

	/**
	 * 就诊目的的自然语言文本，来源于用户填写的就诊诉求，按订单资料返回；不是固定分类编码或封闭枚举。
	 */
	@ApiField("visit_purpose")
	private String visitPurpose;

	/**
	 * 星期序号
	 */
	@ApiField("week_num")
	private String weekNum;

	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	public String getAgentId() {
		return this.agentId;
	}
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getBussType() {
		return this.bussType;
	}
	public void setBussType(String bussType) {
		this.bussType = bussType;
	}

	public List<MedicalRegisterButtonInfo> getButtonList() {
		return this.buttonList;
	}
	public void setButtonList(List<MedicalRegisterButtonInfo> buttonList) {
		this.buttonList = buttonList;
	}

	public String getCampusName() {
		return this.campusName;
	}
	public void setCampusName(String campusName) {
		this.campusName = campusName;
	}

	public String getCancelReason() {
		return this.cancelReason;
	}
	public void setCancelReason(String cancelReason) {
		this.cancelReason = cancelReason;
	}

	public String getCancelTime() {
		return this.cancelTime;
	}
	public void setCancelTime(String cancelTime) {
		this.cancelTime = cancelTime;
	}

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public Date getCreateTime() {
		return this.createTime;
	}
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public String getDate() {
		return this.date;
	}
	public void setDate(String date) {
		this.date = date;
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

	public String getDiseaseDescription() {
		return this.diseaseDescription;
	}
	public void setDiseaseDescription(String diseaseDescription) {
		this.diseaseDescription = diseaseDescription;
	}

	public List<String> getDiseaseImageItemList() {
		return this.diseaseImageItemList;
	}
	public void setDiseaseImageItemList(List<String> diseaseImageItemList) {
		this.diseaseImageItemList = diseaseImageItemList;
	}

	public String getDiseaseName() {
		return this.diseaseName;
	}
	public void setDiseaseName(String diseaseName) {
		this.diseaseName = diseaseName;
	}

	public String getDoctorId() {
		return this.doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctorInnerId() {
		return this.doctorInnerId;
	}
	public void setDoctorInnerId(String doctorInnerId) {
		this.doctorInnerId = doctorInnerId;
	}

	public String getDoctorLogo() {
		return this.doctorLogo;
	}
	public void setDoctorLogo(String doctorLogo) {
		this.doctorLogo = doctorLogo;
	}

	public String getDoctorName() {
		return this.doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getDoctorTitle() {
		return this.doctorTitle;
	}
	public void setDoctorTitle(String doctorTitle) {
		this.doctorTitle = doctorTitle;
	}

	public String getExtInfo() {
		return this.extInfo;
	}
	public void setExtInfo(String extInfo) {
		this.extInfo = extInfo;
	}

	public Boolean getFirstVisitWithDoctor() {
		return this.firstVisitWithDoctor;
	}
	public void setFirstVisitWithDoctor(Boolean firstVisitWithDoctor) {
		this.firstVisitWithDoctor = firstVisitWithDoctor;
	}

	public String getHintMessage() {
		return this.hintMessage;
	}
	public void setHintMessage(String hintMessage) {
		this.hintMessage = hintMessage;
	}

	public String getHosInstitutionCode() {
		return this.hosInstitutionCode;
	}
	public void setHosInstitutionCode(String hosInstitutionCode) {
		this.hosInstitutionCode = hosInstitutionCode;
	}

	public String getHospitalGrade() {
		return this.hospitalGrade;
	}
	public void setHospitalGrade(String hospitalGrade) {
		this.hospitalGrade = hospitalGrade;
	}

	public String getHospitalId() {
		return this.hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getHospitalLogo() {
		return this.hospitalLogo;
	}
	public void setHospitalLogo(String hospitalLogo) {
		this.hospitalLogo = hospitalLogo;
	}

	public String getHospitalName() {
		return this.hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}

	public String getHospitalTelNumber() {
		return this.hospitalTelNumber;
	}
	public void setHospitalTelNumber(String hospitalTelNumber) {
		this.hospitalTelNumber = hospitalTelNumber;
	}

	public String getHospitalUniqCode() {
		return this.hospitalUniqCode;
	}
	public void setHospitalUniqCode(String hospitalUniqCode) {
		this.hospitalUniqCode = hospitalUniqCode;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public String getIsvDisplayFirstPageUrl() {
		return this.isvDisplayFirstPageUrl;
	}
	public void setIsvDisplayFirstPageUrl(String isvDisplayFirstPageUrl) {
		this.isvDisplayFirstPageUrl = isvDisplayFirstPageUrl;
	}

	public String getIsvDisplayLogo() {
		return this.isvDisplayLogo;
	}
	public void setIsvDisplayLogo(String isvDisplayLogo) {
		this.isvDisplayLogo = isvDisplayLogo;
	}

	public String getIsvDisplayName() {
		return this.isvDisplayName;
	}
	public void setIsvDisplayName(String isvDisplayName) {
		this.isvDisplayName = isvDisplayName;
	}

	public String getIsvName() {
		return this.isvName;
	}
	public void setIsvName(String isvName) {
		this.isvName = isvName;
	}

	public String getJumpUrl() {
		return this.jumpUrl;
	}
	public void setJumpUrl(String jumpUrl) {
		this.jumpUrl = jumpUrl;
	}

	public String getMainOpenId() {
		return this.mainOpenId;
	}
	public void setMainOpenId(String mainOpenId) {
		this.mainOpenId = mainOpenId;
	}

	public String getMainUserId() {
		return this.mainUserId;
	}
	public void setMainUserId(String mainUserId) {
		this.mainUserId = mainUserId;
	}

	public String getNewOrderStatus() {
		return this.newOrderStatus;
	}
	public void setNewOrderStatus(String newOrderStatus) {
		this.newOrderStatus = newOrderStatus;
	}

	public String getNewOrderStatusDesc() {
		return this.newOrderStatusDesc;
	}
	public void setNewOrderStatusDesc(String newOrderStatusDesc) {
		this.newOrderStatusDesc = newOrderStatusDesc;
	}

	public String getNumberSeqNo() {
		return this.numberSeqNo;
	}
	public void setNumberSeqNo(String numberSeqNo) {
		this.numberSeqNo = numberSeqNo;
	}

	public String getOrderDetailUrl() {
		return this.orderDetailUrl;
	}
	public void setOrderDetailUrl(String orderDetailUrl) {
		this.orderDetailUrl = orderDetailUrl;
	}

	public String getOrderId() {
		return this.orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getOrderStatus() {
		return this.orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getOutOrderId() {
		return this.outOrderId;
	}
	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}

	public String getPatientId() {
		return this.patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getPatientName() {
		return this.patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getPayType() {
		return this.payType;
	}
	public void setPayType(String payType) {
		this.payType = payType;
	}

	public String getPeriod() {
		return this.period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}

	public String getPickupEndTime() {
		return this.pickupEndTime;
	}
	public void setPickupEndTime(String pickupEndTime) {
		this.pickupEndTime = pickupEndTime;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getRegisterDate() {
		return this.registerDate;
	}
	public void setRegisterDate(String registerDate) {
		this.registerDate = registerDate;
	}

	public String getRegisterEvaluate() {
		return this.registerEvaluate;
	}
	public void setRegisterEvaluate(String registerEvaluate) {
		this.registerEvaluate = registerEvaluate;
	}

	public String getRegisterFee() {
		return this.registerFee;
	}
	public void setRegisterFee(String registerFee) {
		this.registerFee = registerFee;
	}

	public String getRegisterHintMsg() {
		return this.registerHintMsg;
	}
	public void setRegisterHintMsg(String registerHintMsg) {
		this.registerHintMsg = registerHintMsg;
	}

	public String getRegisterHosDetailLoc() {
		return this.registerHosDetailLoc;
	}
	public void setRegisterHosDetailLoc(String registerHosDetailLoc) {
		this.registerHosDetailLoc = registerHosDetailLoc;
	}

	public String getRegisterLineNumber() {
		return this.registerLineNumber;
	}
	public void setRegisterLineNumber(String registerLineNumber) {
		this.registerLineNumber = registerLineNumber;
	}

	public String getRegisterTicket() {
		return this.registerTicket;
	}
	public void setRegisterTicket(String registerTicket) {
		this.registerTicket = registerTicket;
	}

	public String getRegisterTime() {
		return this.registerTime;
	}
	public void setRegisterTime(String registerTime) {
		this.registerTime = registerTime;
	}

	public String getRegisterType() {
		return this.registerType;
	}
	public void setRegisterType(String registerType) {
		this.registerType = registerType;
	}

	public String getRegisterTypeDesc() {
		return this.registerTypeDesc;
	}
	public void setRegisterTypeDesc(String registerTypeDesc) {
		this.registerTypeDesc = registerTypeDesc;
	}

	public String getReimburseClaimStatus() {
		return this.reimburseClaimStatus;
	}
	public void setReimburseClaimStatus(String reimburseClaimStatus) {
		this.reimburseClaimStatus = reimburseClaimStatus;
	}

	public String getReimburseText() {
		return this.reimburseText;
	}
	public void setReimburseText(String reimburseText) {
		this.reimburseText = reimburseText;
	}

	public String getReimburseUrl() {
		return this.reimburseUrl;
	}
	public void setReimburseUrl(String reimburseUrl) {
		this.reimburseUrl = reimburseUrl;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

	public String getScmInfo() {
		return this.scmInfo;
	}
	public void setScmInfo(String scmInfo) {
		this.scmInfo = scmInfo;
	}

	public String getStatusReason() {
		return this.statusReason;
	}
	public void setStatusReason(String statusReason) {
		this.statusReason = statusReason;
	}

	public Boolean getSupportRefund() {
		return this.supportRefund;
	}
	public void setSupportRefund(Boolean supportRefund) {
		this.supportRefund = supportRefund;
	}

	public List<String> getTags() {
		return this.tags;
	}
	public void setTags(List<String> tags) {
		this.tags = tags;
	}

	public TreatTips getTreatTips() {
		return this.treatTips;
	}
	public void setTreatTips(TreatTips treatTips) {
		this.treatTips = treatTips;
	}

	public String getUnit() {
		return this.unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getUnivDepartmentId() {
		return this.univDepartmentId;
	}
	public void setUnivDepartmentId(String univDepartmentId) {
		this.univDepartmentId = univDepartmentId;
	}

	public Date getUpdateTime() {
		return this.updateTime;
	}
	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public String getVisitPurpose() {
		return this.visitPurpose;
	}
	public void setVisitPurpose(String visitPurpose) {
		this.visitPurpose = visitPurpose;
	}

	public String getWeekNum() {
		return this.weekNum;
	}
	public void setWeekNum(String weekNum) {
		this.weekNum = weekNum;
	}

}
