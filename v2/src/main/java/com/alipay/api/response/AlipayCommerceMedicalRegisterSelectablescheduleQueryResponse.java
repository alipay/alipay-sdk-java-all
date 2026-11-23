package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.DoctorHospitalScheduleInfoDTO;
import com.alipay.api.domain.ReigsterServiceInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.selectableschedule.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 11:17:59
 */
public class AlipayCommerceMedicalRegisterSelectablescheduleQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4611145685417253248L;

	/** 
	 * 是否命中已下载阿福人群包
	 */
	@ApiField("afu_download_match_crowd")
	private Boolean afuDownloadMatchCrowd;

	/** 
	 * 科室名称
	 */
	@ApiField("department_name")
	private String departmentName;

	/** 
	 * 医生黄页链接
	 */
	@ApiField("detail_url")
	private String detailUrl;

	/** 
	 * 医生简介
	 */
	@ApiField("doctor_desc")
	private String doctorDesc;

	/** 
	 * 医生性别
	 */
	@ApiField("doctor_gender")
	private String doctorGender;

	/** 
	 * 医生id
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/** 
	 * 灵知医生id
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
	 * 学术职称
	 */
	@ApiField("education_title")
	private String educationTitle;

	/** 
	 * 切流阿福文案信息
	 */
	@ApiField("flow_to_aq_model")
	private String flowToAqModel;

	/** 
	 * 医生是否存在近14天可用号源
	 */
	@ApiField("has_available_source")
	private Boolean hasAvailableSource;

	/** 
	 * 是否还有更多数据
	 */
	@ApiField("has_more")
	private Boolean hasMore;

	/** 
	 * null
	 */
	@ApiListField("hospital_dep_feature_tags")
	@ApiField("string")
	private List<String> hospitalDepFeatureTags;

	/** 
	 * 医院级别，枚举值 THIRD_CLASS : 三甲 THREE_LEVEL：三级 SECOND_LEVEL：二级 FIRST_LEVEL：一级 HEALTH_CENTER ： 社区卫生服务中心 OTHER ：其他
	 */
	@ApiField("hospital_level")
	private String hospitalLevel;

	/** 
	 * 医院名称
	 */
	@ApiField("hospital_name")
	private String hospitalName;

	/** 
	 * null
	 */
	@ApiListField("hospital_register_info_list")
	@ApiField("doctor_hospital_schedule_info_d_t_o")
	private List<DoctorHospitalScheduleInfoDTO> hospitalRegisterInfoList;

	/** 
	 * 民营公立
	 */
	@ApiField("hospital_type")
	private String hospitalType;

	/** 
	 * 灵知医院主院id
	 */
	@ApiField("hospital_uinq_code")
	private String hospitalUinqCode;

	/** 
	 * true-走多isv聚合模式
	 */
	@ApiField("muti_isv")
	private Boolean mutiIsv;

	/** 
	 * 分页key
	 */
	@ApiField("page_key")
	private String pageKey;

	/** 
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/** 
	 * 医生擅长
	 */
	@ApiField("proficiency")
	private String proficiency;

	/** 
	 * 医生可选预约信息查询返回属性
	 */
	@ApiField("res_prop")
	private String resProp;

	/** 
	 * 若无排班时，则该字段返回描述内容
	 */
	@ApiField("schedule_desc")
	private String scheduleDesc;

	/** 
	 * scm埋点
	 */
	@ApiField("scm_info")
	private String scmInfo;

	/** 
	 * 二级页key
	 */
	@ApiField("second_page_key")
	private String secondPageKey;

	/** 
	 * null
	 */
	@ApiListField("service_info_list")
	@ApiField("reigster_service_info")
	private List<ReigsterServiceInfo> serviceInfoList;

	/** 
	 * 医生职称，枚举值： CHIEF_PHYSICIANS ： 主任医师 DEPUTY_CHIEF_PHYSICIANS ：副主任医师 ATTENDING_PHYSICIANS：主治医师 PHYSICIANS ：医师
	 */
	@ApiField("title")
	private String title;

	/** 
	 * 总条数
	 */
	@ApiField("total_count")
	private Long totalCount;

	public void setAfuDownloadMatchCrowd(Boolean afuDownloadMatchCrowd) {
		this.afuDownloadMatchCrowd = afuDownloadMatchCrowd;
	}
	public Boolean getAfuDownloadMatchCrowd( ) {
		return this.afuDownloadMatchCrowd;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	public String getDepartmentName( ) {
		return this.departmentName;
	}

	public void setDetailUrl(String detailUrl) {
		this.detailUrl = detailUrl;
	}
	public String getDetailUrl( ) {
		return this.detailUrl;
	}

	public void setDoctorDesc(String doctorDesc) {
		this.doctorDesc = doctorDesc;
	}
	public String getDoctorDesc( ) {
		return this.doctorDesc;
	}

	public void setDoctorGender(String doctorGender) {
		this.doctorGender = doctorGender;
	}
	public String getDoctorGender( ) {
		return this.doctorGender;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}
	public String getDoctorId( ) {
		return this.doctorId;
	}

	public void setDoctorInnerId(String doctorInnerId) {
		this.doctorInnerId = doctorInnerId;
	}
	public String getDoctorInnerId( ) {
		return this.doctorInnerId;
	}

	public void setDoctorLogo(String doctorLogo) {
		this.doctorLogo = doctorLogo;
	}
	public String getDoctorLogo( ) {
		return this.doctorLogo;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getDoctorName( ) {
		return this.doctorName;
	}

	public void setEducationTitle(String educationTitle) {
		this.educationTitle = educationTitle;
	}
	public String getEducationTitle( ) {
		return this.educationTitle;
	}

	public void setFlowToAqModel(String flowToAqModel) {
		this.flowToAqModel = flowToAqModel;
	}
	public String getFlowToAqModel( ) {
		return this.flowToAqModel;
	}

	public void setHasAvailableSource(Boolean hasAvailableSource) {
		this.hasAvailableSource = hasAvailableSource;
	}
	public Boolean getHasAvailableSource( ) {
		return this.hasAvailableSource;
	}

	public void setHasMore(Boolean hasMore) {
		this.hasMore = hasMore;
	}
	public Boolean getHasMore( ) {
		return this.hasMore;
	}

	public void setHospitalDepFeatureTags(List<String> hospitalDepFeatureTags) {
		this.hospitalDepFeatureTags = hospitalDepFeatureTags;
	}
	public List<String> getHospitalDepFeatureTags( ) {
		return this.hospitalDepFeatureTags;
	}

	public void setHospitalLevel(String hospitalLevel) {
		this.hospitalLevel = hospitalLevel;
	}
	public String getHospitalLevel( ) {
		return this.hospitalLevel;
	}

	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public String getHospitalName( ) {
		return this.hospitalName;
	}

	public void setHospitalRegisterInfoList(List<DoctorHospitalScheduleInfoDTO> hospitalRegisterInfoList) {
		this.hospitalRegisterInfoList = hospitalRegisterInfoList;
	}
	public List<DoctorHospitalScheduleInfoDTO> getHospitalRegisterInfoList( ) {
		return this.hospitalRegisterInfoList;
	}

	public void setHospitalType(String hospitalType) {
		this.hospitalType = hospitalType;
	}
	public String getHospitalType( ) {
		return this.hospitalType;
	}

	public void setHospitalUinqCode(String hospitalUinqCode) {
		this.hospitalUinqCode = hospitalUinqCode;
	}
	public String getHospitalUinqCode( ) {
		return this.hospitalUinqCode;
	}

	public void setMutiIsv(Boolean mutiIsv) {
		this.mutiIsv = mutiIsv;
	}
	public Boolean getMutiIsv( ) {
		return this.mutiIsv;
	}

	public void setPageKey(String pageKey) {
		this.pageKey = pageKey;
	}
	public String getPageKey( ) {
		return this.pageKey;
	}

	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}
	public String getPlatformCode( ) {
		return this.platformCode;
	}

	public void setProficiency(String proficiency) {
		this.proficiency = proficiency;
	}
	public String getProficiency( ) {
		return this.proficiency;
	}

	public void setResProp(String resProp) {
		this.resProp = resProp;
	}
	public String getResProp( ) {
		return this.resProp;
	}

	public void setScheduleDesc(String scheduleDesc) {
		this.scheduleDesc = scheduleDesc;
	}
	public String getScheduleDesc( ) {
		return this.scheduleDesc;
	}

	public void setScmInfo(String scmInfo) {
		this.scmInfo = scmInfo;
	}
	public String getScmInfo( ) {
		return this.scmInfo;
	}

	public void setSecondPageKey(String secondPageKey) {
		this.secondPageKey = secondPageKey;
	}
	public String getSecondPageKey( ) {
		return this.secondPageKey;
	}

	public void setServiceInfoList(List<ReigsterServiceInfo> serviceInfoList) {
		this.serviceInfoList = serviceInfoList;
	}
	public List<ReigsterServiceInfo> getServiceInfoList( ) {
		return this.serviceInfoList;
	}

	public void setTitle(String title) {
		this.title = title;
	}
	public String getTitle( ) {
		return this.title;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	public Long getTotalCount( ) {
		return this.totalCount;
	}

}
