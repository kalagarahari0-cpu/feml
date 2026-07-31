/**
 * 
 */
package com.honda.cart2.web.eventcreation;


import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.model.SelectItem;

import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager; import org.apache.logging.log4j.Logger;
import org.primefaces.component.datatable.DataTable;
import org.primefaces.context.RequestContext;
import org.primefaces.event.CloseEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.TabChangeEvent;
import org.primefaces.event.data.FilterEvent;
import org.primefaces.model.DualListModel;

import com.honda.cart2.common.dvo.AbstractDVO;
import com.honda.cart2.common.dvo.DropdownDVO;
import com.honda.cart2.common.dvo.HashMapDVO;
import com.honda.cart2.common.dvo.KeyValuePairDVO;
import com.honda.cart2.common.dvo.ListDVO;
import com.honda.cart2.common.dvo.RequestDVO;
import com.honda.cart2.common.dvo.ResponseDVO;
import com.honda.cart2.common.dvo.UserInfoDVO;
import com.honda.cart2.common.exception.ApplicationException;
import com.honda.cart2.common.util.ApplicationConstantsIF;
import com.honda.cart2.common.util.Utility;
import com.honda.cart2.common.web.AbstractBackingBean;
import com.honda.cart2.dataaccess.eventcreation.CostChangeReasonDVO;
import com.honda.cart2.dataaccess.eventcreation.DailyExchangeRateDVO;
import com.honda.cart2.dataaccess.eventcreation.ESSBaseModelDVO;
import com.honda.cart2.dataaccess.eventcreation.EventCreationSQLIF;
import com.honda.cart2.dataaccess.eventcreation.EventDVO;
import com.honda.cart2.dataaccess.eventcreation.EventDetailsDVO;
import com.honda.cart2.dataaccess.eventcreation.EventModelCodesDVO;
import com.honda.cart2.dataaccess.eventcreation.EventStagesDVO;
import com.honda.cart2.dataaccess.eventcreation.EventStatusDVO;
import com.honda.cart2.dataaccess.eventcreation.ExchangeRateDVO;
import com.honda.cart2.dataaccess.eventcreation.FrameEngineMissionDVO;
import com.honda.cart2.dataaccess.eventcreation.MTODVO;
import com.honda.cart2.dataaccess.eventcreation.MTOSearchDVO;
import com.honda.cart2.dataaccess.eventcreation.RawMaterialPriceDVO;
import com.honda.cart2.dataaccess.eventcreation.RawMaterialSupplierDVO;
import com.honda.cart2.dataaccess.eventcreation.RequestedApplicationDVO;
import com.honda.cart2.dataaccess.eventcreation.SourceDVO;
import com.honda.cart2.service.eventcreation.EventCreationService;

/**
 * @author vcc88135
 * 
 */
@ManagedBean(name = "createEventBackingBean")
@SessionScoped
public class CreateEventBackingBean extends AbstractBackingBean implements ApplicationConstantsIF , Serializable {

	private static Logger logger = LogManager
			.getLogger(CreateEventBackingBean.class);
	@ManagedProperty(value = "#{eventCreationService}")
	// Service class injected
	EventCreationService eventCreationService;

	private ArrayList m_arlEventList;
	private String m_strEventName;
	private int m_nEventRevision;
	private String m_strEventDesc;
	private String m_strEventType;
	private String m_strProductType;
	private String m_strEventStageCodeSrch;
	private String m_strEventStageDescSrch;
	private List m_eventStagesList;
	private List equoteList;
	private String m_strBudgetEventTiming;
	private String m_strVehicleType;
	private String m_strMassProdYear;
	private String m_strMassProdMonth;
	private String m_strMassProdCustomID;
	private String m_strModel;
	private boolean m_bFrame;
	private String m_strEventStage;
	private boolean m_bEngine;
	private boolean m_bMission;
	private String m_strDoorCode;
	private String m_strNewModelCustomID;
	private HashMapDVO hashMapDVO;
	private HashMap hMap;
	private SelectItem selectItem = null;
	private HashMap m_hmpModel;
	private HashMap m_hmpModelDetails;
	private HashMap m_hmpEventStage;
	private HashMap m_hmpDoorCode;
	private HashMap m_hmpEventStageCode;
	private String m_strCollSeqDlg;
	private String m_strEventStageCodeDlg;
	private String m_strEventStageDescDlg;
	private EventStagesDVO selectedEventStage;
	private Boolean isAddOperation = true;
	private List<SourceDVO> availableEventList;
	private SourceDVO m_SAvailableCostEventSourceDVO;
	private SourceDVO m_SelectedPartEventSourceDVO;
	private SourceDVO m_SelectedCostEventSourceDVO;
	private SourceDVO m_SelectedCostNewModelEventSourceDVO;
	private SourceDVO m_SelectedInvestmentEventSourceDVO;
	private SourceDVO m_SAvailableInvestmentEventSourceDVO;
	private SourceDVO m_SAvailablePartEventSourceDVO;
	private SourceDVO m_SCostNewModelEventSourceDVO;
	private List<SourceDVO> m_lAvailablePartEventList;
	private List<SourceDVO> m_lAvailableCostEventList;
	private List<SourceDVO> m_lAvailableCostSourceNewModelEventList;
	private List<SourceDVO> m_lAvailableInvestmentEventList;
	private List<SourceDVO> m_lSelectedPartEventList;
	private List<SourceDVO> m_lSelectedCostEventList;
	private List<SourceDVO> m_lSelectedInvestmentEventList;
	private List<SourceDVO> m_lSelectedCostSourceNewModelEventList;
	private List<RequestedApplicationDVO> m_lRequestedApplList;
	private List<RequestedApplicationDVO> m_lRequestedApplListFltr;
	private List<RequestedApplicationDVO> m_lSelectedRequestedApplList;
	private String m_strPartSource = "TS";
	private Boolean m_bConvCurrForEvent;
	private Boolean m_bE2event;
	private Boolean m_bExcludeEventPopupList;
	private Boolean m_bGenAmortizationVol;
	private LinkedHashMap m_hmpPriorEvent;
	private LinkedHashMap m_hmpPlantTarget;
	private LinkedHashMap m_hmpModelYear;
	private LinkedHashMap m_hmpProduct;
	private LinkedHashMap m_hmpVehicle;
	private LinkedHashMap m_hmpReqAppModel;
	private LinkedHashMap m_hmpType;
	private LinkedHashMap m_hmpOption;
	private LinkedHashMap m_hmpEventName;
	private String m_strPriorEvent;
	private String m_strPlantTarget;
	private String m_strModelYear;
	private String m_strProduct;
	private String m_strVehicle;
	private String m_strReqAppModel;
	private String m_strType;
	private String m_strOption;
	private List<EventStatusDVO> m_lEventStatuslList;
	private DualListModel<KeyValuePairDVO> m_dataEntryList = new DualListModel(
			new ArrayList<KeyValuePairDVO>(),new ArrayList<KeyValuePairDVO>());
	private List<ExchangeRateDVO> m_arlExcRateList;
	private List<FrameEngineMissionDVO> m_arlFEMList;
	private ExchangeRateDVO m_selectedExchngRate;
	private ExchangeRateDVO m_addEditExchngRate;
	private FrameEngineMissionDVO m_selectedFEMLink;
	private LinkedHashMap m_hmapCurrency;
	private Boolean isDeleteEnabled = true;
	private FrameEngineMissionDVO m_addUpdateFEMDVO;
	private String m_strConfirmationMsg;
	private String action; 
	private LinkedHashMap m_hmapFrameMTO;
	private LinkedHashMap m_hmapEngineMTO;
	private LinkedHashMap m_hmapMissionMTO;
	private LinkedHashMap m_hmapFrameDetailMTO;
	private LinkedHashMap m_hmapEngineDetailMTO;
	private LinkedHashMap m_hmapMissionDetailMTO;
	private String m_strSelectedFrameMTO;
	private String m_strSelectedEngineMTO;
	private String m_strSelectedMissionMTO;
	
	//Event Model Codes screen
	private BigDecimal m_dblModelYear;
	private LinkedHashMap m_hmpDoors;
	private String m_strDoors;
	private EventModelCodesDVO selectedEventModelCode;
	private List m_eventModelCodesList;
	
	private String m_strModelDlg;
	private String m_strDoorsDlg;
	private BigDecimal m_dblModelYearDlg;
	private Date m_dateEffBegDateDlg;
	private String m_strEventModelCodeDlg;
	private String selectedChildDlg;
	private String childDlgHeader;
	private String childDlgPage;
	private String dlgWidth;
	private String dlgHeight;
	
	//Raw Material Supplier screen
	private String m_strSupplierNumber;
	private String m_strHAMPlantLocCode;
	private String m_strVehicleModelCode;
	private String m_strCalcMethod;
	private String m_strISOCurrencyCode;
	private String m_strRawMaterialCode;
	
	private LinkedHashMap m_hmpSupplierNumber;
	private LinkedHashMap m_hmpHAMPlantLocCode;
	private LinkedHashMap m_hmpVehicleModelCode;
	private LinkedHashMap m_hmpCalcMethod;
	private LinkedHashMap m_hmpISOCurrencyCode;
	private LinkedHashMap m_hmpRawMaterialCode;
	
	private List m_rawMaterialSupplierList;
	private RawMaterialSupplierDVO selectedRawMaterialSupplier;
	
	//Daily Exchange Rate screen
	private Date m_dateDateField;
	private BigDecimal m_decExchangeRate;
	
	private List m_dailyExchangeRateList;
	private DailyExchangeRateDVO selectedDailyExchangeRate;
	
	//Raw Material Price screen
	private BigDecimal m_decPrice;
	private String m_strUOM;
	
	private RawMaterialPriceDVO selectedRawMaterialPrice;
	private List m_rawMaterialPriceList;
	
	private LinkedHashMap m_hmpUOM;
	
	// ESSBase model screen
	private String m_strProductIdCode;
	private String m_strItemCode;
	private String m_strTargetModel;
	private LinkedHashMap m_hmpTargetModel;
	private List m_essbaseModelList;
	private HashMap<String,String> itemCodeMap = new HashMap<String,String>();
	private ESSBaseModelDVO selectedESSBaseModel;
	
	// Maintain event activity screen
	private BigDecimal m_decEventRevNo;
	private String m_strCostEventName;
	private String m_strEventActCode;
	
	private LinkedHashMap m_hmpEventActCode;
	private LinkedHashMap m_hmpEventNameAll;
	private List<RequestedApplicationDVO> m_lAvailableRequestedApplList;
	private List<RequestedApplicationDVO> m_lAvailableSelectedRequestedApplList;
	private Boolean m_bIsReqAppRecAvailable;
	private LinkedHashMap m_hmpColor;
	private String m_strColor;
	private RequestedApplicationDVO m_RequestedApplDetailsDVO;
	private RequestedApplicationDVO m_RequestedApplSelectedDVO;
	private List<RequestedApplicationDVO> m_lRequestedApplToDeleteSelectedDVOList;
	private RequestedApplicationDVO m_RequestedApplFinalDVO;
	private RequestedApplicationDVO m_SelectedDuplicateMTOApplDVO;
	private List<RequestedApplicationDVO> m_lRequestedApplSelectedDVOList;
	private List<RequestedApplicationDVO> m_lAvailableProdVolRequestedApplList;
	private List<RequestedApplicationDVO> m_lProdVolRequestedApplSelectedDVOList;
	private List<RequestedApplicationDVO> m_lRequestedApplToRemoveSelectedDVOList;
	private List<RequestedApplicationDVO> m_lAvailableProdVolRequestedApplListFltr;
	private List<RequestedApplicationDVO> m_lDuplicateMTOApplList;
	private List<RequestedApplicationDVO> m_lDuplicateMTOApplToRemoveSelectedDVOList;
	private List<RequestedApplicationDVO> m_lDuplicateMTOApplFinalToDeleteDVOList;
	private List<RequestedApplicationDVO> m_lDuplicateMTOApplListFltr;
	private String m_strRequestedApplOkApplyClicked;
	
	private String m_strPrevTGTPTCode;
	private String m_strPrevTGTModCode;
	private String m_strPrevMTCType;
	private String m_strPrevMTCOption;
	private String m_strPrevPTColorCode;
	private boolean m_bApplicationEditFlag;
	private boolean m_bApplicationDeleteFlag;
	private Integer tabActiveIndex;
	
	private String m_strLoaded;
	private String m_strModelCode;
	private BigDecimal m_decYear;
	private List m_lEventsList;
	private LinkedHashMap m_hmpModelCode;
	private LinkedHashMap m_hmpEventType;
	private LinkedHashMap m_hmpYear;
	private EventDVO selectedEventDVO;

	private List<RequestedApplicationDVO> m_lAvailableRequestedApplFinalList;	
	
	//MTO Lookup
	private MTOSearchDVO m_mtoSearchDVO = new MTOSearchDVO();
	private LinkedHashMap m_hmapMTOModelYear;
	private LinkedHashMap m_hmapMTOGrade;
	private LinkedHashMap m_hmapMTOVehicle;
	private LinkedHashMap m_hmapMTODoors;
	private LinkedHashMap m_hmapMTOMarket;
	private LinkedHashMap m_hmapMTOModel;
	private LinkedHashMap m_hmapMTOPlant;
	private LinkedHashMap m_hmapMTOType;
	private LinkedHashMap m_hmapMTOCategory;
	private LinkedHashMap m_hmapMTOOption;
	private List<MTOSearchDVO> m_arlMTODetail;
	private MTOSearchDVO m_selectedMTO;
	private String m_strMTOSearchType;
	private EventStatusDVO m_EventStatusDVO;
	private boolean m_bLoaded;
	private int m_nHighestRevision;
	private Date m_dateFrameDate;
	private Date m_dateEngineDate;
	private Date m_dateMissionDate;
	private String m_strActionEvent; 
	private boolean m_bCreateEventFlag;
	private boolean m_bIsCreateEvent;
	private List<SourceDVO> m_lAvailablePartEventListFltr;
	private String m_strCreateEventType;
	private LinkedHashMap m_hmapAvailableActualEvents;
	private LinkedHashMap m_hmapAvailableBudgetEvents;
	private String m_strAvailableActualEvents;
	private String m_strAvailableBudgetEvents;
	private Date m_dateCostEffDate;
	private Date m_dateBudgetEffDate;
	private Integer m_nBudgetMonth;
	private List<SourceDVO> m_lAvailableCostEventListFltr;
	private List<SourceDVO> m_lAvailableCostSourceNewModelEventListFltr;
	private List<SourceDVO> m_lAvailableInvestmentEventListFltr;
	private String m_strKIYear;
	private boolean m_bCostChangeReasonFlag;
	private List<CostChangeReasonDVO> m_lCostChangeReasonlList;
	private List<CostChangeReasonDVO> m_lCostBegEffDateList;
	private CostChangeReasonDVO m_CostChangeReasonSelectedDVO;
	private CostChangeReasonDVO m_CostBegEffDateSelectedDVO;
	private String m_strEventNameCreate;
	private LinkedHashMap m_hmapAvailableActualEventsDtls;
	private LinkedHashMap m_hmapAvailableBudgetEventsDtls;
	private String m_strActionCostChangeReason; 
	private String m_strCostChangeReasonFlag; 
	private HashMap m_hmpCostCategory;
	private HashMap m_hmpCostChangeCode;
	private String m_strCostCategory; 
	private String m_strCostChangeCode; 
	private String m_strPriority;
	private String  m_strConfirmationMsgCCR;
	private boolean m_bCostChangeAddFlag; 
	private String m_strActionCostCategCode;
	private boolean m_bCostCategSelectionFlag; 
	private boolean m_bCostCategDlgOpenFlag;
	private String m_strCostCategCode;
	private boolean m_bRequestedApplicationLoadScreen;
	private String  m_strConfirmationMsgApplication;
	private String m_strActionApplication; 
	private List<RequestedApplicationDVO> m_lAvailableRequestedApplListFltr;
	private List<RequestedApplicationDVO> m_lAvailableRequestedApplFinalListFltr;
	private Date m_datePhPayStartDate;
	private Date m_datePhPayEndDate;
	private boolean m_bCarryFwdPrevEvent;
	private boolean m_bFEMLinkEnableFlag;

	private String m_strBreadCrumbText;

	private List<KeyValuePairDVO> m_lDataEntryUnFrozenList;
	private List<KeyValuePairDVO> m_lDataEntryFrozenList;
	private KeyValuePairDVO addDataEntry;
	private KeyValuePairDVO removeDataEntry;
	private final String MESSAGE_ID_CREATE_EVENT_DETAILS = "eventCreationDetailsFormId:messages";
	private final String MESSAGE_ID_CREATE_EVENT = "createEventFormId:messages";
	private final String MESSAGE_ID_REQUESTED_APPLICATION = "reqAppFormId:messages";
	private final String MESSAGE_ID_DIALOG_FORM = "dialogForm:messages";
	private final String MESSAGE_ID_COST_CHANGE_REASON_FORM = "addEditCostChangeReasonDlgForm:addEditCostChangeReasonMessages";
	private final String MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT = "reqAppFormIdAddEdit:messages";
	private final String MESSAGE_ID_FEM_LINKS = "addEditFEMLinkFormId:messages";
	
	private boolean m_bResetSearchFieldParams = true;
	private String m_strEventYear;
	private EventDVO eventSearchDVO;
	private String m_strParentPage = "createEvent";
	private boolean m_bCreateEventTypeMsgFlag;
	private boolean m_bDescriptionEditable;
	private RequestedApplicationDVO m_RequestedApplicationDVO;
	private boolean m_bAddClickedFromSearchScreen;
	private boolean m_bClearButtonClicked = true;
	private boolean m_bReqAppFindNowClicked;
	
	private List<String> customIdList = new ArrayList<String>();
	private boolean m_bIsCreateModify;
	private HashMap m_hmpMassProdCustomId;
	private String m_strBeginDate;
	private String m_strEndDate;
	private String m_strBeginDateOriginal;
	private String m_strEndDateOriginal;
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * variables used for E2A Actual Events
	 */
	private String m_strE2aYear;
	private String m_strE2aCustomID;
	private String m_strE2aEventName;
	private String m_strE2aEventType; 
	private int m_nE2aEventRevision;
	private String m_strE2aEventDesc;
	private Integer e2aTabActiveIndex;
	private final String MESSAGE_ID_CREATE_E2A_EVENT_DETAILS = "e2aEventCreationDetailsFormId:messages";
	private List<EventDVO> m_newModelEventList;
	private List<EventDVO> m_actualEventList;
	private EventDVO m_selectedNewModelEvent;
	private EventDVO m_selectedActualEvent;
	private String m_strSelectedNmEventName;
	private String m_strSelectedActEventName;
	private EventDVO m_actEventSelectedOnDbClk;
	private EventDVO m_nmEventSelectedOnDbClk;
	
	
	/* Project Id:- PR03601
	 * Changes Done: List for View Copy BOM List is added
	 */
	private List<RequestedApplicationDVO> m_lViewCopyBOMList;
	private RequestedApplicationDVO m_ViewBomListDVO;
	
	private boolean m_bFreezed;
	private boolean m_bnewmodel; 
	
	private boolean m_bProdVolBtnClicked;
	private boolean m_bProdVolValidated;
	
	/* Project Id:- PR03601 Phase 3
	 */
	private String m_strMassProdCIPSCompany;
	private HashMap m_hmpMassProdIPSCompany;
	private boolean m_bolIsIPSUser=false;
	private String m_strAvailableMonthlyEventsForIPS;
	private HashMap m_hmpAvailableMonthlyEventsForIPS;
	private String m_strAvailableIPSEventsForIPS;
	private HashMap m_hmpAvailableIPSEventsForIPS;
	
	//phase 3 create IPS EVENt
	
	private String m_strIPSCompany;
	private LinkedHashMap m_hmapAvailableIPSBudgetEventsDtls;
	private LinkedHashMap m_hmapAvailableIPSBudgetEvents;
	private String m_strAvailableIPSBudgetEvents;
	private List<String> ipsCompanyList = new ArrayList<String>();
	private String mandatoryIPS="";
	
	private String m_strDailyCostLoadDate;
	
	private HashMap m_hmpBIMKiYear;


	public HashMap getM_hmpBIMKiYear() {
		return m_hmpBIMKiYear;
	}

	public void setM_hmpBIMKiYear(HashMap kiYear) {
		m_hmpBIMKiYear = kiYear;
	}

	private HashMap m_hmpBIMCustomId;
	private String m_strBIMCustomID;
	private String m_strBIMKiYear;
	


	public String getM_strBIMKiYear() {
		return m_strBIMKiYear;
	}

	public void setM_strBIMKiYear(String kiYear) {
		m_strBIMKiYear = kiYear;
	}

	public String getM_strBIMCustomID() {
		return m_strBIMCustomID;
	}

	public void setM_strBIMCustomID(String customID) {
		m_strBIMCustomID = customID;
	}

	public HashMap getM_hmpBIMCustomId() {
		return m_hmpBIMCustomId;
	}

	public void setM_hmpBIMCustomId(HashMap customId) {
		m_hmpBIMCustomId = customId;
	}

	private String m_strBIMEventVersion;
	
	

	public String getM_strBIMEventVersion() {
		return m_strBIMEventVersion;
	}

	public void setM_strBIMEventVersion(String eventVersion) {
		m_strBIMEventVersion = eventVersion;
	}




	/**
	 *  
	 */
	public CreateEventBackingBean() {
		logger.debug("Entering CreateEventBackingBean()");
		if(!FacesContext.getCurrentInstance().getViewRoot().getViewId().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.XHTML_FILES_PATH+"searchevent.xhtml"))
			clearManagedBeansFromSession("createEventBackingBean");
		logger.debug("Exiting CreateEventBackingBean()");
	}

	@PostConstruct
	public void init() {
		try {
			eventSearchDVO = new EventDVO();
			if(FacesContext.getCurrentInstance().getViewRoot().getViewId().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.XHTML_FILES_PATH+"createevent.xhtml") ||
				   FacesContext.getCurrentInstance().getViewRoot().getViewId().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.XHTML_FILES_PATH+"createEventDetails.xhtml") ||
				   FacesContext.getCurrentInstance().getViewRoot().getViewId().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.XHTML_FILES_PATH+"requestedapplicationdetails.xhtml")	)
					{
						populateNewModelDropDown();
						populateBIMEventCreationFields();
					}
			/* Project Id:- PR03601
			 * Changes Done: Adding custom Id list based on Role
			 */
			m_bolIsIPSUser=false;
			if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.ADMINISTRATOR.value))
				customIdList.add("AUT");
			else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.PSPADMINISTRATOR.value)) 
				customIdList.add("PSP");
			else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.MEX_ADMIN.value)) 
				customIdList.add("MEX");
			else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HAM_Administrator.value)||
					getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HCM_Administrator.value)||
					getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HDM_Administrator.value)||
					getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMA_Administrator.value)||
					getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMIN_Administrator.value)){ 
				m_bolIsIPSUser=true;
				
				customIdList.add("IPS");
				if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HAM_Administrator.value))
				{
					ipsCompanyList.add("HAM");
				}
				else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HCM_Administrator.value))
				{
					ipsCompanyList.add("HCM");
				}
				else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMA_Administrator.value))
				{
					ipsCompanyList.add("HMA");
				}
				else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMIN_Administrator.value))
				{
					ipsCompanyList.add("HMIN");
				}
				else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HDM_Administrator.value))
				{
					ipsCompanyList.add("HDM");
				}
			}
			setFieldFocus("eventCreationDetailsFormId:formFocusIDDynamic", "eventCreationDetailsFormId:eventDesc");
		} catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_EVENT);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT);
		}
	}
	private void clearBeanVariables(){
		m_strEventName = null;
		m_nEventRevision = 0;
		m_nHighestRevision = 0;
		m_strEventType = null;
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method retrieves the event details for E2 To Actual event in following conditions
	 * Modify event from Create Event screen
	 * Modify event from Search Event screen
	 * @param selectedEventDVO
	 * @return
	 */
	public String searchE2aEventDetailsClicked(EventDVO selectedEventDVO){
		logger.debug("\n Entering searchE2aEventDetailsClicked() "); 
		RequestDVO requestDVO = new RequestDVO();
		HashMap<String,String> eventTypes = null;
	
		eventTypes = new HashMap<String, String>();
		eventTypes.put("BUDGET COST EVENT", "BUCE");
		eventTypes.put("MASS PRODUCTION COST EVENT", "MPCE");
		eventTypes.put("NEW MODEL COST EVENT", "NMCE");
		eventTypes.put("E2 TO ACTUAL COST EVENT", "E2CE");
			
		m_strE2aEventName = selectedEventDVO.getM_strEventName();
		m_strE2aEventDesc = selectedEventDVO.getM_strEventDesc();
		m_strE2aEventType = eventTypes.get(selectedEventDVO.getM_strEventType());
		m_nE2aEventRevision = selectedEventDVO.getM_nEventRevision();
		m_bLoaded = "Yes".equals(selectedEventDVO.getM_strLoaded()) ? true : false;
		m_bIsCreateEvent = false;
		
		requestDVO.setM_abstractDVO(selectedEventDVO);
		ResponseDVO responseDVO = null;
		try {
			responseDVO = eventCreationService.getE2aEventDetails(requestDVO);
			
			if(responseDVO != null){
				hashMapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
				hMap = hashMapDVO.getM_hmpMap();
				
				EventDVO actEventDetailsDVO = (EventDVO) hMap
						.get(ApplicationConstantsIF.HMAP_KEY.EVENT_DETAILS +"_ACT");
				m_actEventSelectedOnDbClk = new EventDVO();
				
				m_actEventSelectedOnDbClk.setM_nEventRevision(actEventDetailsDVO.getM_nEventRevision());
				m_actEventSelectedOnDbClk.setM_strEventName(actEventDetailsDVO.getM_strEventName());
				
				String formattedActRev = m_actEventSelectedOnDbClk.getM_nEventRevision()!=null ? " - " +String.format("%03d", m_actEventSelectedOnDbClk.getM_nEventRevision()) : "";
				m_strSelectedActEventName = m_actEventSelectedOnDbClk.getM_strEventName() +formattedActRev;
				
				EventDVO nmEventDetailsDVO = (EventDVO) hMap
				.get(ApplicationConstantsIF.HMAP_KEY.EVENT_DETAILS +"_NM");
				m_nmEventSelectedOnDbClk = new EventDVO();
		
				m_nmEventSelectedOnDbClk.setM_nEventRevision(nmEventDetailsDVO.getM_nEventRevision());
				m_nmEventSelectedOnDbClk.setM_strEventName(nmEventDetailsDVO.getM_strEventName());
				
				String formattedNmRev = m_nmEventSelectedOnDbClk.getM_nEventRevision()!=null ? " - " +String.format("%03d", m_nmEventSelectedOnDbClk.getM_nEventRevision()) : "";
				m_strSelectedNmEventName = m_nmEventSelectedOnDbClk.getM_strEventName() +formattedNmRev; 
			}
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		
		logger.debug("\n Exiting searchE2aEventDetailsClicked() "); 
		return createE2aEvent();
	}

	public String searchEventDetailsClicked(EventDVO selectedEventDVO){
		logger.debug("\n Entering searchEventDetailsClicked() "); 
		RequestDVO requestDVO = new RequestDVO();
		HashMap<String,String> eventTypes = null;
	
		eventTypes = new HashMap<String, String>();
		eventTypes.put("BUDGET COST EVENT", "BUCE");
		eventTypes.put("MASS PRODUCTION COST EVENT", "MPCE");
		eventTypes.put("NEW MODEL COST EVENT", "NMCE");
		eventTypes.put("E2A ACTUAL EVENT", "E2CE");
			
		m_strEventName = selectedEventDVO.getM_strEventName();
		m_strEventDesc = selectedEventDVO.getM_strEventDesc();
		m_strEventType = eventTypes.get(selectedEventDVO.getM_strEventType());
		m_nEventRevision = selectedEventDVO.getM_nEventRevision();
		m_bLoaded = "Yes".equals(selectedEventDVO.getM_strLoaded()) ? true : false;
		m_bIsCreateEvent = false;
		//Project Id: PR03601 CART 2 Phase 2: Setting Begin and End dates 
		m_strBeginDate = selectedEventDVO.getM_strBeginDate();
		m_strEndDate = selectedEventDVO.getM_strEndDate();
		m_strBeginDateOriginal = selectedEventDVO.getM_strBeginDate();
		m_strEndDateOriginal = selectedEventDVO.getM_strEndDate();
		
		m_strParentPage = "eventSearch";
		if(m_strEventType.equalsIgnoreCase("MPCE"))
		{
			if( m_strEventName.contains("E2")){
				m_bnewmodel = true;
			} else {
				m_bnewmodel  = false;
			}
		}
		//Project Id: PR03601 CART 2 Phase 2: Custom Id for MPC events based on logged-in user
		if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.ADMINISTRATOR.value)){
			m_strMassProdCustomID = ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPACTUAL.value;
		}
		else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.PSPADMINISTRATOR.value)){
			m_strMassProdCustomID = ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPPSP.value;
		}
		else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.MEX_ADMIN.value)){
			m_strMassProdCustomID = ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPMEX.value; 
		}
		else if(m_bolIsIPSUser){
			m_strMassProdCustomID = ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPIPS.value;
		}
		
		requestDVO.setM_abstractDVO(selectedEventDVO);
		ResponseDVO responseDVO = null;
		try {
			responseDVO = eventCreationService.getEventDetails(requestDVO);
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		hashMapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
		hMap = hashMapDVO.getM_hmpMap();
		EventDetailsDVO eventDetailsDVO = (EventDetailsDVO) hMap
				.get(ApplicationConstantsIF.HMAP_KEY.EVENT_DETAILS);
		
		/**
		 * Project Id: PR03601 CART 2 Phase 2.
		 * Changes Done: Commenting the Frame, Engine and Mission dates. 
		 * As the said dates are removed from Event Details screen. 
		 */
		
		m_strPartSource = eventDetailsDVO.getM_strPartSourceCode();
		m_bExcludeEventPopupList= eventDetailsDVO.getM_intEventVisibleCode() == 1 ? true : false;
		m_bE2event = eventDetailsDVO.getM_intE2EventCode() == 1 ? true : false;
		m_bGenAmortizationVol = eventDetailsDVO.getM_intCalcAmortCode() == 1 ? true : false;
		m_bConvCurrForEvent = eventDetailsDVO.getM_intSupCostTranCode() == 1 ? true : false;
		m_strProductType = eventDetailsDVO.getM_strProductIdCode();
		m_dateCostEffDate = eventDetailsDVO.getM_dateCostEffDate();
		m_dateBudgetEffDate = eventDetailsDVO.getM_dateBudgetEffDate();
		m_nBudgetMonth = eventDetailsDVO.getM_nBudgetMonth();
		m_strAvailableActualEvents = eventDetailsDVO.getM_strAvailableActualEvents();
		m_strAvailableBudgetEvents = eventDetailsDVO.getM_strAvailableBudgetEvents();
		m_datePhPayStartDate = eventDetailsDVO.getM_datePhPayStartDate();
		m_datePhPayEndDate = eventDetailsDVO.getM_datePhPayEndDate();
		m_strEventYear = eventDetailsDVO.getM_strEventDate();
		m_strAvailableIPSEventsForIPS=eventDetailsDVO.getM_strAvailableIPSEventsForIPS();
		m_strAvailableMonthlyEventsForIPS=eventDetailsDVO.getM_strAvailableMonthlyEventsForIPS();
		/**
		 * Project Id: PR03601 CART 2 Phase 3.
		 * Changes Done: set selected IPS Budget Event for IPS User 
		 * Previous IPS Budegt Event selected. 
		 */
		if(m_bolIsIPSUser)
		{
			m_strAvailableIPSBudgetEvents = eventDetailsDVO.getM_strAvailableIPSBudgetEvents();
		}

		logger.debug("\n Exiting searchEventDetailsClicked() ");
		return createEvent();
	}
	public String addNewEventFromSearchEvent(EventDVO selectedEventDVO){
		
		m_strParentPage = "eventSearch";
		return "createevent?faces-redirect=true";
	}
	
	
	public String addNewEventClicked(){
		logger.debug("Entering addNewEventClicked() "); 

		return "createevent?faces-redirect=true";
		
	}
	
	private void populateNewModelDropDown() throws ApplicationException {
		
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO =  new RequestDVO();
		List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
		AbstractDVO abstractDVO = new AbstractDVO();
		//Dropdown object for event stage code
		DropdownDVO obj = null;
		
obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.MODEL_DROPDOWN,
		  EventCreationSQLIF.EVENT_MODEL_CODE_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null,true);
		  inList.add(obj);
	      obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.EVENT_STAGE_DROPDOWN,
		  EventCreationSQLIF.EVENT_STAGE_CODE_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);

		  inList.add(obj);
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.DOORS_DROPDOWN,
		  EventCreationSQLIF.DOOR_CODE_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_DESC_TEXT_COLUMN,null);

		  inList.add(obj);
			abstractDVO.setObject(inList);
			requestDVO.setM_abstractDVO(abstractDVO);
			
			responseDVO = eventCreationService.populateDropdown(requestDVO);
		
		LinkedHashMap<String,LinkedHashMap<Object,Object>> outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
		m_hmpEventStage = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.EVENT_STAGE_DROPDOWN);
		m_hmpDoorCode = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.DOORS_DROPDOWN);
		LinkedHashMap<Object , Object> allDetailMap = new LinkedHashMap<Object, Object>();
		allDetailMap = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.MODEL_DROPDOWN);
		m_hmpModelDetails = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.ADDITIONAL_DETAIL_MAP);
		m_hmpModel = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.DROPDOWN_MAP);
		
	}
	
	private void populateBIMEventCreationFields() throws ApplicationException {
		m_hmpBIMCustomId = new HashMap<String, String>();
		m_hmpBIMKiYear = new HashMap<String, String>();
		int kiYear = convertYearMonthToKIYear(Calendar.getInstance().get(Calendar.YEAR), Calendar.getInstance().get(Calendar.MONTH)+1);
		m_hmpBIMKiYear.put(kiYear+"KI",kiYear+"KI");
		m_hmpBIMCustomId.put(ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPBIM.value, ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPBIM.value);
		
	}


	/**
	 * 
	 * This method is used for fetching values of all the tabs for Loaded/Not-Loaded events.
	 * Within this method all the validations during the load of the Details page are being performed like enabling/disabling tabs or fields.
	 * The landing tab is also decided from this method.
	 * @return
	 */
	public String createEvent() {
		logger.debug("\nEntering createEvent() method ...");
		try{
		ResponseDVO responseDVO = null;
		// call to Service layer through Dependency Injection
		m_strConfirmationMsg = null;
		if(m_strCreateEventType!=null)
			m_strEventType = m_strCreateEventType;
		if(m_strEventNameCreate!=null)
			m_strEventName = m_strEventNameCreate;
		
		/* Project Id:- PR03601
		 Changes Done: m_strProductType set to check the radio button of Product*/
		 
		if("ACT".equalsIgnoreCase(m_strVehicleType)||"AUT".equalsIgnoreCase(m_strVehicleType)||"ACT".equalsIgnoreCase(m_strMassProdCustomID))
			m_strProductType="4";
		else if("PSP".equalsIgnoreCase(m_strVehicleType)||"PSP".equalsIgnoreCase(m_strMassProdCustomID))
			m_strProductType="2";
		else if("MEX".equalsIgnoreCase(m_strVehicleType)||"MEX".equalsIgnoreCase(m_strMassProdCustomID))
			m_strProductType="4";
		else if("IPS".equalsIgnoreCase(m_strVehicleType)||"IPS".equalsIgnoreCase(m_strMassProdCustomID)){
			m_strProductType="5";
			m_strPartSource="EOX";
			
			Date date=new Date();
			date.setDate(1);
			date.setHours(0);
			date.setMinutes(0);
			date.setSeconds(0);
			SimpleDateFormat cDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			String ccDate = cDate.format(date);
			if(m_strBeginDate==null || (m_strBeginDate!=null&&m_strBeginDate.trim().isEmpty())){
				setM_strBeginDate(ccDate);
			}
			
			Calendar.getInstance().getActualMaximum(Calendar.DAY_OF_MONTH);
			date.setDate(Calendar.getInstance().getActualMaximum(Calendar.DAY_OF_MONTH));
			date.setHours(23);
			date.setMinutes(59);
			date.setSeconds(59);
			ccDate = cDate.format(date);
			if(m_strEndDate==null || (m_strEndDate!=null&&m_strEndDate.trim().isEmpty())){
				setM_strEndDate(ccDate);
			}
		}
		
		clearCreateEventVariables();
		m_bResetSearchFieldParams = true;
		m_strCreateEventType = null;
		if(m_bIsCreateEvent){
		m_nEventRevision = 0;
		if(m_nHighestRevision >= 0){
			m_nEventRevision = ++m_nHighestRevision;
		}else{
			m_nEventRevision = 0;
		}
		}
		
		
		RequestDVO requestDVO = instantiateRequestDVO();
		EventDVO eventDVO = new EventDVO();
		eventDVO.setM_strEventName(null!= m_strEventName ?m_strEventName.toUpperCase() : m_strEventName );

		eventDVO.setM_nEventRevision(m_nEventRevision);
		eventDVO.setM_strEventDesc(null!=m_strEventDesc ? m_strEventDesc.toUpperCase() : m_strEventDesc);
		eventDVO.setM_strEventType(m_strEventType);
		eventDVO.setM_strMassProdCustomID(m_strMassProdCustomID);
		if(m_bIsCreateEvent){
			Date currentdate = new Date();
			
			if("BUCE".equals(m_strEventType)){
				int ki = Integer.parseInt(m_strKIYear.substring(0, m_strKIYear.toUpperCase().indexOf('K')));
				Date costEffDate = new Date();
				costEffDate.setDate(1);
				costEffDate.setMonth(3);
				costEffDate.setYear(ki + 23); // + 23 because setYear adds 1900 to parameter passed
				Date budgetEffDate = new Date();
				budgetEffDate.setDate(1);
				budgetEffDate.setMonth(0);
				budgetEffDate.setYear(ki + 23); // + 23 because setYear adds 1900 to parameter passed
				m_dateCostEffDate =  costEffDate;
				m_dateBudgetEffDate = budgetEffDate;
				m_nBudgetMonth = 15;
			}
		} 
		
		if("BIM".equals(m_strEventType)){
			requestDVO.setM_abstractDVO(eventDVO);
			boolean eventBIMCreated = eventCreationService.createBIMEvent(requestDVO);
			if(eventBIMCreated){
				return "index?faces-redirect=true";
			}
		}
			
		if("BUCE".equals(m_strEventType)){
			m_bCostChangeReasonFlag = true;
			populateBudgetEventDetails();
		}else if("MPCE".equals(m_strEventType)){
			if(m_bLoaded){
				m_bCostChangeReasonFlag = false;
			}else{
				m_bCostChangeReasonFlag = true;
			}
		}else if("NMCE".equals(m_strEventType)){
			m_bCostChangeReasonFlag = false;
		}
			
		 
		requestDVO.setM_abstractDVO(eventDVO);
		if(m_bolIsIPSUser&&"MPCE".equals(m_strEventType)){
			populateEventsListForIPS();
		}
		else{
			populateSourceEventList(requestDVO);
		}
		
		/**
		 * If condition to populate the begin and End date for the already selected event.
		 */
		if("MPCE".equals(m_strEventType) && (null==getM_strBeginDate() || ""==getM_strBeginDate()) && (null==getM_strEndDate() || ""==getM_strEndDate()) && null!=m_SelectedCostEventSourceDVO){
			RequestDVO requestDVOInternal = instantiateRequestDVO();
			
			requestDVOInternal.setM_abstractDVO(m_SelectedCostEventSourceDVO);
			setM_strBeginDate(eventCreationService.compareEventEndDateDailyCostLoadDate(requestDVOInternal));
			SimpleDateFormat cDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			cDate.setTimeZone(TimeZone.getTimeZone("EST5EDT"));
			String ccDate = cDate.format(new Date());
			requestDVOInternal = instantiateRequestDVO();
			requestDVOInternal.setM_abstractDVO(eventDVO);
			String strLoadDate = eventCreationService.fetchEventLoadDate(requestDVOInternal);
			setM_strEndDate((strLoadDate!=null && !strLoadDate.equals("")) ? strLoadDate : ccDate);
			setM_strBeginDateOriginal(getM_strBeginDate());
			setM_strEndDateOriginal(getM_strEndDate());
		}
		if("MPCE".equals(m_strEventType))
				setM_strDailyCostLoadDate(eventCreationService.populateDailyCostLoadDate(m_strEventName,m_nEventRevision));
		if(null!= m_lAvailablePartEventList && m_lAvailablePartEventList.size()>0){
			m_SAvailablePartEventSourceDVO = m_lAvailablePartEventList.get(0);
		}
		if(null!= m_lAvailableCostEventList && m_lAvailableCostEventList.size()>0){
			m_SAvailableCostEventSourceDVO = m_lAvailableCostEventList.get(0);
		}
		if(null!= m_lAvailableInvestmentEventList && m_lAvailableInvestmentEventList.size()>0){
			m_SAvailableInvestmentEventSourceDVO = m_lAvailableInvestmentEventList.get(0);
		}
		
		if(("MPCE".equals(m_strEventType) || ("BUCE".equals(m_strEventType) && m_bLoaded))&& !m_bolIsIPSUser)
			getSelectedRequestedApplicationDetails();
		
		if("BUCE".equals(m_strEventType)){
			if(m_bLoaded){
				if(m_strEventName!=null && m_strEventName.contains("IPS"))
					tabActiveIndex=6;
				else
					tabActiveIndex = 0;
			}else{
				tabActiveIndex = 6;
			}
			
		}else{
			tabActiveIndex = 0;
		}
		loadEventStatus();
		
		getCostChangeReasonList();

		if(m_bLoaded){
			if(m_strEventName.substring(m_strEventName.length()-2,m_strEventName.length()).equals("FE") || m_strEventName.substring(m_strEventName.length()-2,m_strEventName.length()).equals("FB")||m_strEventName.indexOf("ACT") >= 0){
				m_bFEMLinkEnableFlag = true;
			}
			m_bDescriptionEditable = checkEventFreezeConditions();
			m_bFreezed = m_bDescriptionEditable;
			populateEventSecurity(requestDVO);
			populateExchangeRates(requestDVO);
			populateFrameEngineMissionLinks(requestDVO);
		}
		
		if(("IPS".equalsIgnoreCase(m_strMassProdCustomID))&&"MPCE".equalsIgnoreCase(m_strEventType)){
			m_strBreadCrumbText = ("Actual") + " - " + m_strEventName + " - "+ m_nEventRevision;
		}else{
			m_strBreadCrumbText = ("BUCE".equals(m_strEventType) ? "Budget Event" : "MPCE".equals(m_strEventType) ? "Mass Production Event" : "New Model Event") + " - " + m_strEventName + " - "+ m_nEventRevision;
		}
		
		logger.debug("\nExiting createEvent() method ...");
		} catch(ApplicationException ex){
			handleApplicationException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		} catch(Exception ex){
			handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return "createEventDetails?faces-redirect=true";
	}
	
	public void getBeginEndDateIPS(){
		try {
			logger.debug("\nEntering getBeginEndDateIPS() method ...");
			if(m_strAvailableIPSEventsForIPS!=null&&!m_strAvailableIPSEventsForIPS.isEmpty()){
				m_SelectedCostEventSourceDVO=new SourceDVO();
				String[] priorEventNameRevNoEndDateIPS=m_strAvailableIPSEventsForIPS.split("--");
				String[] priorEventNameRevNoIPS=priorEventNameRevNoEndDateIPS[0].split(":");
				m_SelectedCostEventSourceDVO.setM_strEventName(m_strEventName);
				m_SelectedCostEventSourceDVO.setM_nEventRevision(m_nEventRevision);
				m_SelectedCostEventSourceDVO.setM_strPriorEventName(priorEventNameRevNoIPS[0]);
				m_SelectedCostEventSourceDVO.setM_nPriorEventRevision(Integer.parseInt(priorEventNameRevNoIPS[1]));
				
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
											   
				m_SelectedCostEventSourceDVO.setM_strPreviousEventEndDate((priorEventNameRevNoEndDateIPS.length>1)?formatter.parse(priorEventNameRevNoEndDateIPS[1]):null);
		        
				RequestDVO requestDVO=instantiateRequestDVO();
				requestDVO.setM_abstractDVO(m_SelectedCostEventSourceDVO);
				setM_strBeginDate(eventCreationService.compareEventEndDateDailyCostLoadDate(requestDVO));

				EventDVO eventDVO = new EventDVO();
				eventDVO.setM_strEventName(null!= m_strEventName ?m_strEventName.toUpperCase() : m_strEventName );

				eventDVO.setM_nEventRevision(m_nEventRevision);
				eventDVO.setM_strEventDesc(null!=m_strEventDesc ? m_strEventDesc.toUpperCase() : m_strEventDesc);
				eventDVO.setM_strEventType(m_strEventType);
				eventDVO.setM_strMassProdCustomID(m_strMassProdCustomID);

				SimpleDateFormat cDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				cDate.setTimeZone(TimeZone.getTimeZone("EST5EDT"));
				String ccDate = cDate.format(new Date());
				requestDVO = instantiateRequestDVO();
				requestDVO.setM_abstractDVO(eventDVO);
				String strLoadDate = eventCreationService.fetchEventLoadDate(requestDVO);
				setM_strEndDate((strLoadDate!=null && !strLoadDate.equals("")) ? strLoadDate : ccDate);
			}else{
				setM_strBeginDate("");
				setM_strEndDate("");
			}
			logger.debug("\nExiting getBeginEndDateIPS() method ...");
		}catch(ApplicationException ex){
			handleApplicationException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}catch (Exception e) {e.printStackTrace();
			handleSystemException(e, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method populates Actual and New Model events and navigates to the
	 * Event Details screen for E2 To Actual events 
	 * @return
	 */
	public String createE2aEvent(){
		
		logger.debug("\nEntering createE2aEvent() method ...");
		try{
			ResponseDVO responseDVO = null;
			
			m_strConfirmationMsg = null;
			if(m_strCreateEventType!=null)
				m_strE2aEventType = m_strCreateEventType;
			if(m_strEventNameCreate!=null)
				m_strE2aEventName = m_strEventNameCreate;
			
			m_strCreateEventType = null;
			if(m_bIsCreateEvent){
				m_nE2aEventRevision = 0;
				
				if(m_nHighestRevision >= 0){
					m_nE2aEventRevision = ++m_nHighestRevision;
				}
			}
			
			if(m_strE2aEventName.trim().endsWith("E2A"))
				m_strProductType = "4";
			else if(m_strE2aEventName.trim().endsWith("E2P"))
				m_strProductType = "2";
			
			populateE2aEventDetails();
			
			m_strBreadCrumbText = "E2 To Actual Event" + " - " + m_strE2aEventName + " - "+ m_nE2aEventRevision;
			
			
			RequestDVO requestDVO = instantiateRequestDVO();
			EventDVO e2aEventDVO = new EventDVO();
			e2aEventDVO.setM_strEventName(m_strE2aEventName);

			e2aEventDVO.setM_nEventRevision(m_nE2aEventRevision);
			
			requestDVO.setM_abstractDVO(e2aEventDVO);
			if(m_bLoaded){
				m_bDescriptionEditable = true;
				populateEventSecurity(requestDVO);
			}
			
			logger.debug("\nExiting createE2aEvent method ...");
		}
		catch(ApplicationException ex){
			handleApplicationException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		} catch(Exception ex){
			handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return "createE2aEventDetails?faces-redirect=true";
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method populates the Actual and New Model events table on 
	 * Event Details screen for E2 To Actual events
	 * @throws ApplicationException
	 */
	private void populateE2aEventDetails() throws ApplicationException{
		ResponseDVO responseDVO = null;
		RequestDVO reqDVO = instantiateRequestDVO();
		
		//Retrieve all new model events
		responseDVO = eventCreationService.getNewModelEventListForE2a(reqDVO);
		if(responseDVO != null){
			hashMapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
			hMap = hashMapDVO != null ? hashMapDVO.getM_hmpMap() : null;
			
			m_newModelEventList = hMap != null ? (ArrayList) hMap.get(ApplicationConstantsIF.HMAP_KEY.E2A_NEW_MODEL_EVENT_DETAILS) : null;
			if(m_newModelEventList != null && m_newModelEventList.size() != 0){
				m_selectedNewModelEvent = (EventDVO) m_newModelEventList.get(0);
			}
			
		}
		
		//Retrieve all actual events
		responseDVO = eventCreationService.getActualEventListForE2a(reqDVO);
		if(responseDVO != null){
			hashMapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
			hMap = hashMapDVO != null ? hashMapDVO.getM_hmpMap() : null;
			
			m_actualEventList = hMap != null ? (ArrayList) hMap.get(ApplicationConstantsIF.HMAP_KEY.E2A_ACTUAL_EVENT_DETAILS) : null;
			if(m_actualEventList != null && m_actualEventList.size() != 0){
				m_selectedActualEvent = (EventDVO) m_actualEventList.get(0);
			}
			
		}
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method populates the 'Selected New Model Event' field with event name selected from the table
	 */
	public void onNewModelEventSelection(){
		m_nmEventSelectedOnDbClk = m_selectedNewModelEvent;
		
		String formattedRev = m_nmEventSelectedOnDbClk.getM_nEventRevision()!=null ? " - " +String.format("%03d", m_nmEventSelectedOnDbClk.getM_nEventRevision()) : "";
		m_strSelectedNmEventName = m_nmEventSelectedOnDbClk.getM_strEventName() +formattedRev;
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method populates the 'Selected Actual Event' field with event name selected from the table
	 */
	public void onActualEventSelection(){
		m_actEventSelectedOnDbClk = m_selectedActualEvent;
		
		String formattedRev = m_actEventSelectedOnDbClk.getM_nEventRevision()!=null ? " - " +String.format("%03d", m_actEventSelectedOnDbClk.getM_nEventRevision()) : "";
		m_strSelectedActEventName = m_actEventSelectedOnDbClk.getM_strEventName() +formattedRev;
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method is called on click of 'Remove' button w.r.t New Model Events
	 * clears the New model event selection
	 */
	public void removeSelectedNewModelEvent(){
		m_strSelectedNmEventName = "";
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method is called on click of 'Remove' button w.r.t Actual Events
	 * clears the Actual event selection
	 */
	public void removeSelectedActualEvent(){
		m_strSelectedActEventName = "";
	}
	
	/**
	 * This method clears all the variables of create event page.
	 */
	private void clearCreateEventVariables(){
		m_strEventNameCreate = null;
		m_strModel = null;
		m_bFrame = false;
		m_strEventStage = null;
		m_bEngine = false;
		m_strDoorCode = null;
		m_bMission = false;
		m_strNewModelCustomID = null;
		m_strBudgetEventTiming = null;
		m_strVehicleType = null;
		m_bDescriptionEditable = false;
		m_bFreezed = false;
		m_strIPSCompany = null;
	}
	/**
	 * This method clears all the variables of create event details.
	 */
	private void clearCreateEventDetailsVariables(){
		m_bExcludeEventPopupList = false;
		m_bGenAmortizationVol = false;
		m_bE2event = false;
		m_bConvCurrForEvent = false;
		m_bCostChangeReasonFlag = true;
		m_bRequestedApplicationLoadScreen = false;
	}
	/**
	 * This method fetches the Cost Change Reason details for any event.
	 */
	private void getCostChangeReasonList() throws ApplicationException{
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO = new RequestDVO();
		EventDVO eventDVO =  new EventDVO();
		eventDVO.setM_strEventName(m_strEventName);
		eventDVO.setM_nEventRevision(m_nEventRevision);
		eventDVO.setM_bIsEventLoaded(m_bLoaded);
		requestDVO.setM_abstractDVO(eventDVO);
		responseDVO = eventCreationService.getCostChangeReasonList(requestDVO);
		
		hashMapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
		hMap = hashMapDVO.getM_hmpMap();
		m_lCostChangeReasonlList = (ArrayList) hMap
		.get(ApplicationConstantsIF.HMAP_KEY.COST_CHANGE_REASON_LIST);
		if(null!=m_lCostChangeReasonlList && m_lCostChangeReasonlList.size()>0){
			m_CostChangeReasonSelectedDVO = m_lCostChangeReasonlList.get(0);
		}
		m_lCostBegEffDateList = (ArrayList) hMap
		.get(ApplicationConstantsIF.HMAP_KEY.COST_BEG_EFF_DATE_LIST);
		if(null!=m_lCostBegEffDateList && m_lCostBegEffDateList.size()>0){
			m_CostBegEffDateSelectedDVO = m_lCostBegEffDateList.get(0);
		}
	}
	
	/**
	 * This method fetches the Frame Engine details for any event. This details are only being fetched if the following satisfy
	 * Event type : New Model
	 * Loaded Status :Yes
	 * The last 2 alphabets of the Event Name : Either 'FE' or 'FB'
	 * 
	 * @param requestDVO
	 * @throws ApplicationException
	 */
	private void populateFrameEngineMissionLinks(RequestDVO requestDVO) throws ApplicationException {
		ResponseDVO responseDVO = null;
		ListDVO listDVO = new ListDVO();
		responseDVO = eventCreationService.getFrameEngineMissionDetails(requestDVO);
		listDVO = (ListDVO) responseDVO.getM_abstractDVO();
		m_arlFEMList = listDVO.getList();
		if(m_arlFEMList != null && m_arlFEMList.size() != 0){
			m_selectedFEMLink = m_arlFEMList.get(0);
		}
		
	}

	private void populateFEMDropdowns() throws ApplicationException{
		ResponseDVO responseDVO = null;
		RequestDVO reqDVO = new RequestDVO();
		List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
		AbstractDVO abstractDVO = new AbstractDVO();
		LinkedHashMap<Object , Object> allDetailMap = new LinkedHashMap<Object, Object>();
		// , eventDVO.getM_strEventName() , eventDVO.getM_nEventRevision()
		DropdownDVO obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.FRAME_MTO_DROPDOWN,
										  EventCreationSQLIF.MTO_DD,
										  ApplicationConstantsIF.APP_CONSTANTS.FULL_PMTOC_COLUMN,
										  ApplicationConstantsIF.APP_CONSTANTS.FULL_PMTOC_COLUMN, 
										  new Object[]{"F"} , 
										  true);
		inList.add(obj);
		obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.ENGINE_MTO_DROPDOWN,
				  EventCreationSQLIF.MTO_DD,
				  ApplicationConstantsIF.APP_CONSTANTS.FULL_PMTOC_COLUMN,
				  ApplicationConstantsIF.APP_CONSTANTS.FULL_PMTOC_COLUMN, 
				  new Object[]{"E"} ,
				  true );
		inList.add(obj);
		obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.MISSION_MTO_DROPDOWN,
				  EventCreationSQLIF.MTO_DD,
				  ApplicationConstantsIF.APP_CONSTANTS.FULL_PMTOC_COLUMN,
				  ApplicationConstantsIF.APP_CONSTANTS.FULL_PMTOC_COLUMN, 
				  new Object[]{"M"} ,
				  true );
		inList.add(obj);
		abstractDVO.setObject(inList);
		reqDVO.setM_abstractDVO(abstractDVO);
		responseDVO = eventCreationService.populateDropdown(reqDVO);
		LinkedHashMap<String,LinkedHashMap<Object,Object>> outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
		allDetailMap = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.FRAME_MTO_DROPDOWN);
		m_hmapFrameDetailMTO = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.ADDITIONAL_DETAIL_MAP);
		m_hmapFrameMTO = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.DROPDOWN_MAP);
		allDetailMap = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.ENGINE_MTO_DROPDOWN);
		m_hmapEngineDetailMTO = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.ADDITIONAL_DETAIL_MAP);
		m_hmapEngineMTO = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.DROPDOWN_MAP);
		allDetailMap = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.MISSION_MTO_DROPDOWN);
		m_hmapMissionDetailMTO = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.ADDITIONAL_DETAIL_MAP);
		m_hmapMissionMTO = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.DROPDOWN_MAP);
		
	}
	
	/**
	 * This method is used to fetch the details of Exchange Rate which is used in Exchange Rates tab.
	 * 
	 * @param requestDVO
	 * @throws ApplicationException
	 */
	private void populateExchangeRates(RequestDVO requestDVO) throws ApplicationException {
		ResponseDVO responseDVO = null;
		RequestDVO reqDVO = new RequestDVO();
		ListDVO listDVO = new ListDVO();
		responseDVO = eventCreationService.getExchangeRatesDetails(requestDVO);
		listDVO = (ListDVO) responseDVO.getM_abstractDVO();
		m_arlExcRateList = listDVO.getList();
		if(m_arlExcRateList != null && m_arlExcRateList.size() != 0){
			m_selectedExchngRate = (ExchangeRateDVO)m_arlExcRateList.get(0);
		}
		List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
		AbstractDVO abstractDVO = new AbstractDVO();
		DropdownDVO obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.CURRENCY_DROPDOWN,
										  EventCreationSQLIF.CURRENCY_CODE_DD,
										  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
										  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);
		inList.add(obj);
		abstractDVO.setObject(inList);
		reqDVO.setM_abstractDVO(abstractDVO);
		responseDVO = eventCreationService.populateDropdown(reqDVO);
		HashMap<String,HashMap<Object,Object>> outMap = (HashMap<String,HashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
		m_hmapCurrency = (LinkedHashMap) outMap.get(ApplicationConstantsIF.APP_CONSTANTS.CURRENCY_DROPDOWN);
		
	}

	/**
	 * This method is used to fetch the details of Event Security which is used in Event Security tab.
	 * 
	 * @param requestDVO
	 * @throws ApplicationException
	 */
	private void populateEventSecurity(RequestDVO requestDVO) throws ApplicationException {
		ResponseDVO responseDVO = null;
		HashMapDVO outDVO = new HashMapDVO();
	
		responseDVO = eventCreationService.getEventSecurityDetails(requestDVO);
		outDVO = (HashMapDVO)responseDVO.getM_abstractDVO();
		m_lDataEntryUnFrozenList = (List<KeyValuePairDVO>) outDVO.getM_hmpMap().get(ApplicationConstantsIF.HMAP_KEY.UNFROZEN_DATA_ENTRY_LIST);
		m_lDataEntryFrozenList = (List<KeyValuePairDVO>)outDVO.getM_hmpMap().get(ApplicationConstantsIF.HMAP_KEY.FROZEN_DATA_ENTRY_LIST);
		if(m_lDataEntryUnFrozenList != null && m_lDataEntryUnFrozenList.size() != 0){
			addDataEntry = (KeyValuePairDVO)m_lDataEntryUnFrozenList.get(0);
		}
		if(m_lDataEntryFrozenList != null && m_lDataEntryFrozenList.size() != 0){
			removeDataEntry = (KeyValuePairDVO)m_lDataEntryFrozenList.get(0);
		}
		
	}
	
	/**
	 * This method is used to fetch the details of Budget Event dropdown  which is used in Budget Event tab.
	 * 
	 * @param requestDVO
	 * @throws ApplicationException
	 */
	private void populateBudgetEventDetails() throws ApplicationException {
		ResponseDVO responseDVO = null;
		RequestDVO reqDVO = new RequestDVO();
		ListDVO listDVO = new ListDVO();
		
			List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
			AbstractDVO abstractDVO = new AbstractDVO();
			DropdownDVO obj = null;
			
			/* Project Id:- PR03601
			 * Changes Done: Parameters set for POPULATE_AVAIALBLE_ACTUAL_EVENT and POPULATE_AVAIALBLE_BUDGET_EVENT queries making event role dependent
			 */
			Object[] eventRoleParamBUD = new Object[1];
			Object[] eventRoleParamACT = new Object[1];
			if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.ADMINISTRATOR.value)){
				eventRoleParamACT[0]="%ACT%";
			eventRoleParamBUD[0] = "%AUT%";}
			else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.PSPADMINISTRATOR.value)){
				eventRoleParamBUD[0] = "%PSP%";
			eventRoleParamACT[0] = "%PSP%";}
			else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.MEX_ADMIN.value)){
				eventRoleParamBUD[0] = "%MEX%";
			eventRoleParamACT[0] = "%MEX%";}
			/**
			 * Project Id: PR03601 CART 2 Phase 3.
			 * Changes Done: adding IPS vehicle type
			 * Added below IF clause 
			 */
			else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HAM_Administrator.value)
					|| getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HCM_Administrator.value)
					||getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMA_Administrator.value)
					||getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMIN_Administrator.value)
					||getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HDM_Administrator.value)){
				eventRoleParamBUD[0] = "%AUT%";
			eventRoleParamACT[0] = "%IPS%";}
			String role="";
			if(getM_userInfoDVO().getM_strCurrentRole().contains("IPS")){
				role=" AND EEM.PH_COST_EVENT_NAME LIKE '%"+getM_userInfoDVO().getM_strCurrentRole().substring(3, 7).trim()+"%'";
			}
			
			obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.POPULATE_AVAIALBLE_ACTUAL_EVENT_DD,
					  EventCreationSQLIF.POPULATE_AVAIALBLE_ACTUAL_EVENT.replace("--IPS_CONDITION--", role),
					  //ApplicationConstantsIF.APP_CONSTANTS.PH_COST_EVENT_NAME,//Changes made to handle multiple revisions.
					  "EVENT_NAME",
					  ApplicationConstantsIF.APP_CONSTANTS.EVENT_DESC,eventRoleParamACT,true);
			
			inList.add(obj);
			
			
			obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.POPULATE_AVAIALBLE_BUDGET_EVENT_DD,
					  EventCreationSQLIF.POPULATE_AVAIALBLE_BUDGET_EVENT,
					  //ApplicationConstantsIF.APP_CONSTANTS.PH_COST_EVENT_NAME,//Changes made to handle multiple revisions.
					  "EVENT_NAME",
					  ApplicationConstantsIF.APP_CONSTANTS.EVENT_DESC,eventRoleParamBUD,true);
				
				
			inList.add(obj);
			abstractDVO.setObject(inList);
			reqDVO.setM_abstractDVO(abstractDVO);
			responseDVO = eventCreationService.populateDropdown(reqDVO);
			LinkedHashMap<String,LinkedHashMap<Object,Object>> outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
			LinkedHashMap<Object , Object> allDetailMap = new LinkedHashMap<Object, Object>();
			allDetailMap = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.POPULATE_AVAIALBLE_ACTUAL_EVENT_DD);
			m_hmapAvailableActualEventsDtls = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.ADDITIONAL_DETAIL_MAP);
			m_hmapAvailableActualEvents = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.DROPDOWN_MAP);
			
			allDetailMap = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.POPULATE_AVAIALBLE_BUDGET_EVENT_DD);
			m_hmapAvailableBudgetEventsDtls = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.ADDITIONAL_DETAIL_MAP);
			m_hmapAvailableBudgetEvents = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.DROPDOWN_MAP);
			
			/**
			 * Project Id: PR03601 CART 2 Phase 3.
			 * Changes Done: Populate MPC Budget Event for IPS Events only
			 * Added below IF clause 
			 */
			if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HAM_Administrator.value)
					|| getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HCM_Administrator.value)
					||getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMA_Administrator.value)
					||getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMIN_Administrator.value)
					||getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HDM_Administrator.value))
			{ 
				eventRoleParamBUD[0] = "%IPS%";
				obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.POPULATE_AVAIALBLE_BUDGET_EVENT_DD,
						  EventCreationSQLIF.POPULATE_AVAIALBLE_IPS_BUDGET_EVENT.replace("--IPS_CONDITION--", role),
						  //ApplicationConstantsIF.APP_CONSTANTS.PH_COST_EVENT_NAME,//Changes made to handle multiple revisions.
						  "EVENT_NAME",
						  ApplicationConstantsIF.APP_CONSTANTS.EVENT_DESC,eventRoleParamBUD,true);
				
				inList.add(obj);
				abstractDVO.setObject(inList);
				reqDVO.setM_abstractDVO(abstractDVO);
				responseDVO = eventCreationService.populateDropdown(reqDVO);
				outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
				allDetailMap = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.POPULATE_AVAIALBLE_BUDGET_EVENT_DD);
				m_hmapAvailableIPSBudgetEventsDtls = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.ADDITIONAL_DETAIL_MAP);
				m_hmapAvailableIPSBudgetEvents = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.DROPDOWN_MAP);
			}
	}

	/**
	 * This method is used to fetch available Part Source, Cost source and Investment Source list for the 
	 * Part Source, Cost source and Investment Source tabs respectively
	 * Project Id: PR03601 CART 2 Phase 2.
	 * Changes Done: Fetching Cost Source - New Model for Cost Source - New Model Tab.
	 * @param requestDVO
	 * @throws ApplicationException
	 */
	private void populateSourceEventList(RequestDVO requestDVO) throws ApplicationException{
		ResponseDVO responseDVO = null;
		
		responseDVO = eventCreationService.getSourceDetails(requestDVO);
		
		HashMapDVO outDVO = (HashMapDVO)responseDVO.getM_abstractDVO();
		ArrayList availableEventList = (ArrayList)outDVO.getM_hmpMap().get("availableEventList");
		ArrayList availableCostSourceNewModelEventList = (ArrayList)outDVO.getM_hmpMap().get("availableCostSourceNewModelEventList");
		m_lAvailablePartEventList = new ArrayList<SourceDVO>(availableEventList);
		m_lAvailableCostEventList = new ArrayList<SourceDVO>(availableEventList);
		m_lAvailableInvestmentEventList = new ArrayList<SourceDVO>(availableEventList);
		m_lAvailableCostSourceNewModelEventList = new ArrayList<SourceDVO>(availableCostSourceNewModelEventList);
		m_lSelectedPartEventList = (ArrayList)outDVO.getM_hmpMap().get("selectedPartEventList");
		m_lSelectedCostEventList = (ArrayList)outDVO.getM_hmpMap().get("selectedCostEventList");
		m_lSelectedInvestmentEventList = (ArrayList)outDVO.getM_hmpMap().get("selectedInvestmentEventList");
		m_lSelectedCostSourceNewModelEventList = (ArrayList)outDVO.getM_hmpMap().get("selectedCostSourceNewModelEventList");
		
		if(null!= m_lAvailablePartEventList && m_lAvailablePartEventList.size()>0){
			m_SAvailablePartEventSourceDVO = m_lAvailablePartEventList.get(0);
		}
		if(null!= m_lSelectedPartEventList && m_lSelectedPartEventList.size()>0){
			m_SelectedPartEventSourceDVO = m_lSelectedPartEventList.get(0);
		}
		if(null!= m_lAvailableCostEventList && m_lAvailableCostEventList.size()>0){
			m_SAvailableCostEventSourceDVO = m_lAvailableCostEventList.get(0);
		}
		if(null!= m_lSelectedCostEventList && m_lSelectedCostEventList.size()>0){
			m_SelectedCostEventSourceDVO = m_lSelectedCostEventList.get(0);
		}
		if(null!= m_lAvailableInvestmentEventList && m_lAvailableInvestmentEventList.size()>0){
			m_SAvailableInvestmentEventSourceDVO = m_lAvailableInvestmentEventList.get(0);
		}
		if(null!= m_lSelectedInvestmentEventList && m_lSelectedInvestmentEventList.size()>0){
			m_SelectedInvestmentEventSourceDVO = m_lSelectedInvestmentEventList.get(0);
		}
		if(null!= m_lAvailableCostSourceNewModelEventList && m_lAvailableCostSourceNewModelEventList.size()>0){
			m_SCostNewModelEventSourceDVO = m_lAvailableCostSourceNewModelEventList.get(0);
		}
		if(null!= m_lSelectedCostSourceNewModelEventList && m_lSelectedCostSourceNewModelEventList.size()>0){
			m_SelectedCostNewModelEventSourceDVO = m_lSelectedCostSourceNewModelEventList.get(0);
		}
	}
	
	public void onBlurBeginEndDate(String fieldId){
		logger.debug("\n Entering method - onBlurBeginEndDate() in CreateEventBackingBean");
		try{
			if(fieldId.equalsIgnoreCase("beginDateId") && m_strBeginDate!=null && !m_strBeginDate.equalsIgnoreCase("") && !m_strBeginDate.equalsIgnoreCase("____-__-__ __:__:__")){
				String isValid = Utility.getValidDate(m_strBeginDate, new ArrayList<String>(Arrays.asList("yyyy-MM-dd HH:mm:ss")), false);
				if(isValid==null ||isValid==""){
					addMessage(FacesMessage.SEVERITY_WARN, "Please enter a valid date value", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					setM_strBeginDate("");
					setFieldFocus("eventCreationDetailsFormId:formFocusIDDynamic", "eventCreationDetailsFormId:beginDateId");
					RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:beginDateId");
				} else if(m_strEndDate!=null && !m_strEndDate.equalsIgnoreCase("") && !m_strEndDate.equalsIgnoreCase("____-__-__ __:__:__")){
					if(StringUtils.equals(Utility.compareDates(Utility.convertStringToUtilDate(m_strBeginDate, "yyyy-MM-dd HH:mm:ss"), 
							Utility.convertStringToUtilDate(m_strEndDate, "yyyy-MM-dd HH:mm:ss"), "yyyy-MM-dd HH:mm:ss"),
							ApplicationConstantsIF.DATE_COMPARE.GREATERTHAN.value)){
						addMessage(FacesMessage.SEVERITY_WARN, "Begin Date cannot be greater than End Date.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						setFieldFocus("eventCreationDetailsFormId:formFocusIDDynamic", "eventCreationDetailsFormId:beginDateId");
						setM_strBeginDate("");
						RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:beginDateId");
					}
				}
				RequestContext.getCurrentInstance().update(MESSAGE_ID_CREATE_EVENT_DETAILS);
				return;
			} else if(fieldId.equalsIgnoreCase("endDateId") && m_strEndDate!=null && !m_strEndDate.equalsIgnoreCase("") && !m_strEndDate.equalsIgnoreCase("____-__-__ __:__:__")){
				String isValid = Utility.getValidDate(m_strEndDate, new ArrayList<String>(Arrays.asList("yyyy-MM-dd HH:mm:ss")), false);
				if(isValid==null ||isValid==""){
					addMessage(FacesMessage.SEVERITY_WARN, "Please enter a valid date value", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					setM_strEndDate("");
					setFieldFocus("eventCreationDetailsFormId:formFocusIDDynamic", "eventCreationDetailsFormId:endDateId");
					RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:endDateId");
				} else if(m_strBeginDate!=null && !m_strBeginDate.equalsIgnoreCase("") && !m_strBeginDate.equalsIgnoreCase("____-__-__ __:__:__")){
					if(StringUtils.equals(Utility.compareDates(Utility.convertStringToUtilDate(m_strBeginDate, "yyyy-MM-dd HH:mm:ss"), 
							Utility.convertStringToUtilDate(m_strEndDate, "yyyy-MM-dd HH:mm:ss"), "yyyy-MM-dd HH:mm:ss"),
							ApplicationConstantsIF.DATE_COMPARE.GREATERTHAN.value)){
						addMessage(FacesMessage.SEVERITY_WARN, "Begin Date cannot be greater than End Date.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						setFieldFocus("eventCreationDetailsFormId:formFocusIDDynamic", "eventCreationDetailsFormId:endDateId");
						setM_strEndDate("");
						RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:endDateId");
					}
				}
				RequestContext.getCurrentInstance().update(MESSAGE_ID_CREATE_EVENT_DETAILS);
				return;
			}
		
		} catch (Exception exception){
			handleSystemException(exception, "MESSAGE_ID_CREATE_EVENT_DETAILS");
		}
		logger.debug("\n Exiting method - onBlurBeginEndDate() in CreateEventBackingBean");
	}
	
	/**
	 * This is used to Add/Remove entry in Event Security tab.
	 * 
	 * @param action
	 */
	public void onDataEntryTransfer(String action) {
		boolean isSuccess = false;
		boolean isSelected = true;
		RequestDVO requestDVO = instantiateRequestDVO();
        EventDVO eventDVO = new EventDVO();
        //TODO: this needs to be replaced with EventDVO property(member variable)
        
        if((m_strE2aEventType != null)&&(m_strE2aEventType.equalsIgnoreCase("E2CE")))
        {
        	eventDVO.setM_strEventName(m_strE2aEventName);
    		eventDVO.setM_nEventRevision(m_nE2aEventRevision);
        }
        else
        {
	        eventDVO.setM_strEventName(m_strEventName);
			eventDVO.setM_nEventRevision(m_nEventRevision);
        }
		if(null != action && !action.isEmpty()){
			if(action.equalsIgnoreCase("Add")){
				if(null==addDataEntry){
					isSelected = false;
				}else{
					eventDVO.setM_boolIsFrozen(true);
					eventDVO.setDataEntry(addDataEntry);
				}
			}
			else{
				if(null==removeDataEntry){
					isSelected = false;
				}else{
					eventDVO.setM_boolIsFrozen(false);
					eventDVO.setDataEntry(removeDataEntry);
				}
			}
		}
		
		if(!isSelected){
			addMessage(FacesMessage.SEVERITY_INFO, "Please select a record", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}else{
			requestDVO.setM_abstractDVO(eventDVO);
			try {
				isSuccess = eventCreationService.saveDataEntryDetails(requestDVO);
				if(isSuccess){
					if(null != action && !action.isEmpty()){
						if(action.equalsIgnoreCase("Add"))
							addMessage(FacesMessage.SEVERITY_INFO, "Added Successfully", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						else
							addMessage(FacesMessage.SEVERITY_INFO, "Removed Successfully", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					}
					populateEventSecurity(requestDVO);
					 if((m_strE2aEventType != null)&&(m_strE2aEventType.equalsIgnoreCase("E2CE")))
				        {
						 	resetDataGrid("e2aEventCreationDetailsFormId:eventDetailTabView:dataEntryUnFrozen");
							resetDataGrid("e2aEventCreationDetailsFormId:eventDetailTabView:dataEntryFrozen");
				        }
					 else
						 {
							resetDataGrid("eventCreationDetailsFormId:eventDetailTabView:dataEntryUnFrozen");
							resetDataGrid("eventCreationDetailsFormId:eventDetailTabView:dataEntryFrozen");
						 }
				} else {
					if(null != action && !action.isEmpty()){
						if(action.equalsIgnoreCase("Add"))
							addMessage(FacesMessage.SEVERITY_INFO, "Freeze Add Failed!", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						else
							addMessage(FacesMessage.SEVERITY_INFO, "Freeze Delete Failed!", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					}
				}
				m_bDescriptionEditable = checkEventFreezeConditions();
				m_bFreezed = m_bDescriptionEditable;
				//TODO: need to check if reload picklist
				
				//Call Java Batch(OT_CALCULATION) which will calculate OT and save in OTS1
				//CPT-1744 comment OT calculation job
				/*if(action.equalsIgnoreCase("Add") && isSuccess && (eventDVO.getM_strEventName().contains("ACT") ||(eventDVO.getM_strEventName().contains("PSP") && !eventDVO.getM_strEventName().contains("KI")))){
					String path="/appl/was1/CART_BATCH/scripts/cart_batch.sh "+ApplicationConstantsIF.BATCH_NAMES.OT_CALCULATION.value()+" "+eventDVO.getM_strEventName().trim()+":"+eventDVO.getM_nEventRevision();
					logger.info(path);
					Process process = Runtime.getRuntime().exec(path);
				}*/
				//CPT-1744 end
					
			} catch (ApplicationException applicationException) {
				handleApplicationException(applicationException,MESSAGE_ID_CREATE_EVENT_DETAILS);
			}catch (Exception exception) {
				handleSystemException(exception,MESSAGE_ID_CREATE_EVENT_DETAILS);
			}
		}
	}
	
	/**
	 * This method fetches the Parts which are associated with the Event(being created/edited)
	 * 
	 * @param requestDVO
	 * @throws ApplicationException
	 */
	private void getSelectedRequestedApplicationDetails() throws ApplicationException{
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO = instantiateRequestDVO();
		AbstractDVO abstractDVO = new AbstractDVO();
		abstractDVO.setObject(prepareRequestDVOForProdVol());
		requestDVO.setM_abstractDVO(abstractDVO);
		responseDVO = eventCreationService.getSelectedRequestedApplicationDetails(requestDVO);
		ListDVO listDVO = (ListDVO)responseDVO.getM_abstractDVO();
		m_lRequestedApplList = new ArrayList<RequestedApplicationDVO>();
		if(null != listDVO)
			m_lRequestedApplList = (ArrayList)listDVO.getList();
		
		if(null!=m_lRequestedApplList && m_lRequestedApplList.size()>0){
			m_RequestedApplDetailsDVO = m_lRequestedApplList.get(0);
		}
	}
	
	
	/**
	 * This method redirects the user to the Index page(if the Event is being created) 
	 * or to the Search Event Screen(if the event is being Edited).
	 * 
	 * @return
	 */
	public String cancel() {
		m_strEventName = null;
		m_strEventNameCreate = null;
		m_strEventDesc = null;
		m_nEventRevision = -1;
		m_strCreateEventType = null;
		m_bolIsIPSUser=false;
		clearManagedBeansFromSession("createEventBackingBean");
		clearCreateEventDetailsVariables();
		if(m_bCreateEventFlag){
			return "index?faces-redirect=true";
		}else{
			return "searchevent?faces-redirect=true";
		}
	}

	/**
	 * This method is used to delete the existing event.
	 */
	public void deleteEvent(){

		logger.debug("\nEntering deleteEvent() method ...");
		
		RequestDVO requestDVO = new RequestDVO();
		
		EventDVO eventDVO = new EventDVO();
		eventDVO.setM_strEventName(m_strEventName);
		eventDVO.setM_nEventRevision(m_nEventRevision);
		requestDVO.setM_abstractDVO(eventDVO);

		try {
			eventCreationService.deleteEvent(requestDVO);
		} catch (ApplicationException applicationException) {
			handleApplicationException(applicationException);
		}

		logger.debug("\nExiting deleteEvent() method ...");
	}

	
	/**
	 * This method is used to delete the selected Part. User must select an record to delete. Otherwise "Please select a record" will be displayed.
	 * 
	 * @return
	 */
	public String deleteSelectedApplication(){
		RequestDVO requestDVO = new RequestDVO();
		RequestedApplicationDVO applicationDVO = null;
		try {
		if(null == m_lRequestedApplToDeleteSelectedDVOList || m_lRequestedApplToDeleteSelectedDVOList.isEmpty()){
			addMessage(FacesMessage.SEVERITY_INFO, "Please select a record", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}else{
					List<RequestedApplicationDVO> lRequestedApplList = new ArrayList<RequestedApplicationDVO>();
					
					for(RequestedApplicationDVO m_RequestedApplFinalDVO : m_lRequestedApplToDeleteSelectedDVOList){
						applicationDVO = new RequestedApplicationDVO();
						applicationDVO.setM_strPlant(m_RequestedApplFinalDVO.getM_strPlant());
						applicationDVO.setM_strModel(m_RequestedApplFinalDVO.getM_strModel());
						applicationDVO.setM_strMTCType(m_RequestedApplFinalDVO.getM_strMTCType());
						applicationDVO.setM_strMTCOption(m_RequestedApplFinalDVO.getM_strMTCOption());
						applicationDVO.setM_strPartColorCode(m_RequestedApplFinalDVO.getM_strPartColorCode());
						applicationDVO.setM_strEventName(m_strEventName);
						applicationDVO.setM_nRevision(m_nEventRevision);
						
						lRequestedApplList.add(applicationDVO);
					}
					
					ListDVO listDVO = new ListDVO();
					listDVO.setList(lRequestedApplList);
					requestDVO.setM_userInfoDVO(getM_userInfoDVO());
					requestDVO.setM_abstractDVO(listDVO);
					eventCreationService.deleteSelectedApplications(requestDVO,m_bLoaded);
					getSelectedRequestedApplicationDetails();
					//resetDataGrid("eventCreationDetailsFormId:eventDetailTabView:selectedevents8"); Do not clear filter
					RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView:selectedevents8");
					/*m_lRequestedApplList.removeAll(m_lRequestedApplToDeleteSelectedDVOList); Commented in order to reload the data from Data base instead of removing the MTOs selected from the list.
					*/if(null!=m_lRequestedApplListFltr){
						m_lRequestedApplListFltr.removeAll(m_lRequestedApplToDeleteSelectedDVOList);
					}
					m_lRequestedApplToDeleteSelectedDVOList.clear();
					RequestContext.getCurrentInstance().execute("PF('selectedevents8').clearFilters()");
					
			}
		
		} catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_EVENT_DETAILS);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		
		return null;
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2:
	 * This method is called on click of Delete All button on the Requested Application tab.
	 */
	public void deleteAllApplicationReqTabValidation(){
		
		if(null==m_lRequestedApplList || m_lRequestedApplList.isEmpty()){
			addMessage(FacesMessage.SEVERITY_WARN, "No Applications to remove.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			return;
		}
		
		if(null!=m_lRequestedApplToDeleteSelectedDVOList && !m_lRequestedApplToDeleteSelectedDVOList.isEmpty()){
			RequestContext.getCurrentInstance().execute("PF('confirmDialogDeleteAllSeletedReqAppl').show();");
			return;
		}
		
		RequestContext.getCurrentInstance().execute("PF('confirmDialogDeleteAllReqAppl').show();");
	}
	
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2:
	 * This method is called on click of Delete All button on the Requested Application tab after validations are done.
	 * 1. Deletes All selected applications.
	 * 2. Deletes all filtered applications. 
	 */
	public void deleteAllApplicationReqTab(){
		RequestDVO requestDVO = new RequestDVO();
		RequestedApplicationDVO applicationDVO = null;
		if(null != m_lRequestedApplList && !m_lRequestedApplList.isEmpty()){
			try {
				List<RequestedApplicationDVO> lRequestedApplList = new ArrayList<RequestedApplicationDVO>();
				
				if(null != m_lRequestedApplListFltr && !m_lRequestedApplListFltr.isEmpty()){
					for(RequestedApplicationDVO m_RequestedApplFinalDVO : m_lRequestedApplListFltr){
						applicationDVO = new RequestedApplicationDVO();
						applicationDVO.setM_strPlant(m_RequestedApplFinalDVO.getM_strPlant());
						applicationDVO.setM_strModel(m_RequestedApplFinalDVO.getM_strModel());
						applicationDVO.setM_strMTCType(m_RequestedApplFinalDVO.getM_strMTCType());
						applicationDVO.setM_strMTCOption(m_RequestedApplFinalDVO.getM_strMTCOption());
						applicationDVO.setM_strPartColorCode(m_RequestedApplFinalDVO.getM_strPartColorCode());
						applicationDVO.setM_strEventName(m_strEventName);
						applicationDVO.setM_nRevision(m_nEventRevision);
						
						lRequestedApplList.add(applicationDVO);
					}
				}else{
					for(RequestedApplicationDVO m_RequestedApplFinalDVO : m_lRequestedApplList){
						applicationDVO = new RequestedApplicationDVO();
						applicationDVO.setM_strPlant(m_RequestedApplFinalDVO.getM_strPlant());
						applicationDVO.setM_strModel(m_RequestedApplFinalDVO.getM_strModel());
						applicationDVO.setM_strMTCType(m_RequestedApplFinalDVO.getM_strMTCType());
						applicationDVO.setM_strMTCOption(m_RequestedApplFinalDVO.getM_strMTCOption());
						applicationDVO.setM_strPartColorCode(m_RequestedApplFinalDVO.getM_strPartColorCode());
						applicationDVO.setM_strEventName(m_strEventName);
						applicationDVO.setM_nRevision(m_nEventRevision);
						
						lRequestedApplList.add(applicationDVO);
					}
				}
					
				ListDVO listDVO = new ListDVO();
				listDVO.setList(lRequestedApplList);
				requestDVO.setM_userInfoDVO(getM_userInfoDVO());
				requestDVO.setM_abstractDVO(listDVO);
				eventCreationService.deleteSelectedApplications(requestDVO,m_bLoaded);
				m_lRequestedApplList.removeAll(lRequestedApplList);
				if(null!=m_lRequestedApplListFltr){
					m_lRequestedApplListFltr.removeAll(lRequestedApplList);
				}
			
			} catch (ApplicationException e) {
				handleApplicationException(e, MESSAGE_ID_CREATE_EVENT_DETAILS);
			} catch(Exception ex){
				handleSystemException(ex,MESSAGE_ID_CREATE_EVENT_DETAILS);
			}
		}
	}

	/**
	 * This method fetches the Drop-Down values of the Requested application screen.
	 * 
	 * @return
	 */
	public String loadRequestedApplications(){
		try {
			populateReqAppsDropDown();
		
		if(null!=m_lAvailableRequestedApplFinalList){
			m_lAvailableRequestedApplFinalList.clear();
		}
		if(null!=m_lAvailableRequestedApplList){
			m_lAvailableRequestedApplList.clear();
		}
		if(null!=m_lAvailableProdVolRequestedApplList){
			m_lAvailableProdVolRequestedApplList = new ArrayList<RequestedApplicationDVO>();
		}
		/*START - Code block for fetching selected applications and display on click of Load button in Requested application tab in create event */
		RequestDVO requestDVO =  instantiateRequestDVO();
		ResponseDVO responseDVO = null;
		requestDVO = instantiateRequestDVO();
		AbstractDVO abstractDVO = new AbstractDVO();
		abstractDVO.setObject(prepareRequestDVOForProdVol());
		requestDVO.setM_abstractDVO(abstractDVO);	

		responseDVO = eventCreationService.getSelectedRequestedApplicationDetails(requestDVO);
		
		ListDVO listDVO = (ListDVO)responseDVO.getM_abstractDVO();
		if(null != listDVO)
			m_lAvailableRequestedApplFinalList = (ArrayList)listDVO.getList();
		
		/*END - Code block for fetching selected applications and display on click of Load button in Requested application tab in create event */
		m_strPriorEvent = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
		m_strPlantTarget = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
		m_strModelYear = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
		m_strProduct = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
		m_strVehicle = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
		m_strReqAppModel = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
		m_strType = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
		m_strOption = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
		m_bRequestedApplicationLoadScreen = true;
		m_bProdVolBtnClicked = false;
		}catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_EVENT);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT);
		}
		return "requestedapplicationdetails?faces-redirect=true";
	}
	public void clearRequestedAppList(){
		if(m_bReqAppFindNowClicked){
			m_bClearButtonClicked = false;
		}
		//commented as Business do not want the selected app to be cleared.
		
		if(null!=m_lAvailableRequestedApplList){
			m_lAvailableRequestedApplList.clear();
		}
		if(null!=m_lAvailableRequestedApplListFltr){
			m_lAvailableRequestedApplListFltr.clear();
		}
		if(null!=m_lAvailableProdVolRequestedApplList){
			m_lAvailableProdVolRequestedApplList.clear();
		}
		if(null!=m_lAvailableProdVolRequestedApplListFltr){
			m_lAvailableProdVolRequestedApplListFltr.clear();
		}
		
		resetDataGrid("reqAppFormId:selectedApps");
		resetDataGrid("reqAppFormId:prodVolApps");
		
		
		m_bIsReqAppRecAvailable = true;
		m_bProdVolBtnClicked = false;
	}
	private void populateReqAppsDropDown() throws ApplicationException {
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO =  new RequestDVO();
		List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
		AbstractDVO abstractDVO = new AbstractDVO();
		//Dropdown object for event stage code
		DropdownDVO obj = null;
		Object[] eventTypeParam = new Object[1];
		if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.ADMINISTRATOR.value))
			eventTypeParam[0]="%ACT%";
		else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.PSPADMINISTRATOR.value))
			eventTypeParam[0] = "%PSP%";
		else if(getM_userInfoDVO().getM_strCurrentRole().equalsIgnoreCase(ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.MEX_ADMIN.value))
			eventTypeParam[0]="%MEX%";
		obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.PRIOR_EVENT_DROPDOWN,
										  EventCreationSQLIF.PRIOR_EVENT_LIST_DD,
										  ApplicationConstantsIF.APP_CONSTANTS.PH_COST_EVENT_NAME,
										  ApplicationConstantsIF.APP_CONSTANTS.FULL_DESCRIPTION,
										  eventTypeParam,true);
		
		inList.add(obj);
		obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.PLANT_TARGET_DROPDOWN,
				  EventCreationSQLIF.TARGET_PLANT_LIST_ADD_EDIT_APPLICATION_DD,
				  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
				  ApplicationConstantsIF.APP_CONSTANTS.DISPLAY_CODE_COLUMN,null);

		  inList.add(obj);
	      obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.REQ_APP_MODEL_YEAR_DROPDOWN,
		  EventCreationSQLIF.MODEL_YEAR_LIST_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);

		  inList.add(obj);
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.PRODUCT_DROPDOWN,
		  EventCreationSQLIF.PRODUCT_GROUP_LIST_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);

		  inList.add(obj);
		  
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DROPDOWN,
		  EventCreationSQLIF.VEHICLE_CODE_LIST_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.DISPLAY_CODE_COLUMN,null);
		  inList.add(obj);
		  
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.REQ_APP_MODEL_DROPDOWN,
		  EventCreationSQLIF.MODEL_CODE_LIST_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);

		  inList.add(obj);
		  
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN,
		  EventCreationSQLIF.TYPE_CODE_LIST_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);

		  inList.add(obj);
		  
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN,
		  EventCreationSQLIF.OPTION_LIST_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);

		  inList.add(obj);
		  
			abstractDVO.setObject(inList);
			requestDVO.setM_abstractDVO(abstractDVO);
			
		  
		

		
			responseDVO = eventCreationService.populateDropdown(requestDVO);
		
		LinkedHashMap<String,LinkedHashMap<Object,Object>> outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
		m_hmpPlantTarget = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.PLANT_TARGET_DROPDOWN);
		m_hmpModelYear = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.REQ_APP_MODEL_YEAR_DROPDOWN);
		m_hmpProduct = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.PRODUCT_DROPDOWN);
		m_hmpVehicle = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DROPDOWN);
		m_hmpReqAppModel = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.REQ_APP_MODEL_DROPDOWN);
		m_hmpType = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN);
		m_hmpOption = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN);
		LinkedHashMap<Object , Object> allDetailMap = new LinkedHashMap<Object, Object>();
		allDetailMap = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.PRIOR_EVENT_DROPDOWN);
		m_hmpPriorEvent = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.ADDITIONAL_DETAIL_MAP);
		m_hmpEventName = (LinkedHashMap) allDetailMap.get(ApplicationConstantsIF.APP_CONSTANTS.DROPDOWN_MAP);
		
	}
	private void loadEventStatus() throws ApplicationException{
		
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO = new RequestDVO();
		EventDVO eventDVO =  new EventDVO();
		eventDVO.setM_strEventName(m_strEventName);
		eventDVO.setM_nEventRevision(m_nEventRevision);
		eventDVO.setM_bIsEventLoaded(m_bLoaded);
		requestDVO.setM_abstractDVO(eventDVO);
		
		responseDVO = eventCreationService.getEventStatusList(requestDVO);
		
		hashMapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
		hMap = hashMapDVO.getM_hmpMap();
		m_lEventStatuslList = (ArrayList) hMap
		.get(ApplicationConstantsIF.HMAP_KEY.EVENT_STATUS_LIST);
		if(null!=m_lEventStatuslList && m_lEventStatuslList.size()>0){
			m_EventStatusDVO = m_lEventStatuslList.get(0);
		}

	}
	
	public void getGetApplicationList(){
		if(valideteRequestedAppSearch()){
		RequestDVO requestDVO = new RequestDVO();
		resetDataGrid("reqAppFormId:selectedApps");
		RequestedApplicationDVO requestedApplicationDVO = new RequestedApplicationDVO();
		requestedApplicationDVO.setM_strPriorEvent(m_strPriorEvent);
		requestedApplicationDVO.setM_strPlant(m_strPlantTarget);
		requestedApplicationDVO.setM_strModelYear(m_strModelYear);
		requestedApplicationDVO.setM_strProduct(m_strProduct);
		requestedApplicationDVO.setM_strVehicle(m_strVehicle);
		requestedApplicationDVO.setM_strReqAppModel(m_strReqAppModel);
		requestedApplicationDVO.setM_strType(m_strType);
		requestedApplicationDVO.setM_strOption(m_strOption);
		requestedApplicationDVO.setM_strEventName(m_strEventName);
		requestedApplicationDVO.setM_nRevision(m_nEventRevision);
		Date currentdate = new Date();
	    SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
	    String formattedDate = formatter.format(currentdate);
	    requestedApplicationDVO.setM_strTGTProtoBegDate(formattedDate);
	    requestedApplicationDVO.setM_strTGTProtoEndDate(formattedDate);
	    requestedApplicationDVO.setM_strTGTMassBegDate(formattedDate);
	    requestedApplicationDVO.setM_strTGTMassEndDate(formattedDate);
	    if(null != m_strPriorEvent && !ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE.equals(m_strPriorEvent)){
	    	int strPriorEventRev = Integer.parseInt(((LinkedHashMap)(m_hmpPriorEvent.get(m_strPriorEvent))).
	    	get(ApplicationConstantsIF.APP_CONSTANTS.EVENT_REV_NO_COLUMN).toString());
	    	requestedApplicationDVO.setM_nPriorEventRevision(strPriorEventRev);
	    }
	    requestDVO.setM_abstractDVO(requestedApplicationDVO);
	    RequestContext.getCurrentInstance().execute("PF('requestedAppSelectedApps').clearFilters()");
	    resetDataGrid("reqAppFormId:selectedApps");
		ResponseDVO responseDVO = null;
		try {
			responseDVO = eventCreationService.getGetApplicationList(requestDVO);
		} catch (ApplicationException e) {
			handleApplicationException(e);
		}
		ListDVO listDVO = (ListDVO)responseDVO.getM_abstractDVO();
		m_lAvailableRequestedApplList = (ArrayList)listDVO.getList();
		if(null != m_lAvailableRequestedApplList && m_lAvailableRequestedApplList.size()>0){
			m_RequestedApplSelectedDVO = m_lAvailableRequestedApplList.get(0);
			m_bIsReqAppRecAvailable = true;
			m_bClearButtonClicked = false;
			m_bReqAppFindNowClicked = true;
		}else{
			m_bIsReqAppRecAvailable = false;
		}
		}
		
		//Clearing of the Available Application Grid.
		if(null!=m_lAvailableProdVolRequestedApplList)
			m_lAvailableProdVolRequestedApplList.clear();
		if(null!=m_lProdVolRequestedApplSelectedDVOList)
			m_lProdVolRequestedApplSelectedDVOList.clear();
		if(null!=m_lAvailableProdVolRequestedApplListFltr)
			m_lAvailableProdVolRequestedApplListFltr.clear();
		
		resetDataGrid("reqAppFormId:prodVolApps");
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2:
	 * This method is called on hit of Prod Vol button on the requested application screen in order to validate filters.
	 */
	public void validateProdVolApplicationList(){
		logger.debug("\n Entering method - validateProdVolApplicationList() in CreateEventBackingBean");
		
		if(Utility.isStringNullOrEmpty(m_strPriorEvent) && Utility.isStringNullOrEmpty(m_strProduct) && Utility.isStringNullOrEmpty(m_strVehicle)){
			m_bProdVolValidated = false;
			getProdVolumeApplicationList("PROD_VOL_BTN");
			RequestContext.getCurrentInstance().update("reqAppFormId:prodVolApps");
			RequestContext.getCurrentInstance().update("reqAppFormId:addAllApps");
			RequestContext.getCurrentInstance().update("reqAppFormId:messages");
			RequestContext.getCurrentInstance().update("reqAppFormId:filterGridId");
			RequestContext.getCurrentInstance().update("reqAppFormId:selectedApps");
		} else {
			RequestContext.getCurrentInstance().execute("PF('confirmDialogValidateProdVol').show();");
			m_bProdVolValidated = true;
		}
		
		logger.debug("\n Exiting method - validateProdVolApplicationList() in CreateEventBackingBean");
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2:
	 * This method fetches the Application list(MTOs) from production volume loaded in CART.
	 */
	public void getProdVolumeApplicationList(String calledFrom){
		logger.debug("\n Entering method - getGetProdVolumeApplicationList() in CreateEventBackingBean");
		RequestDVO requestDVO = instantiateRequestDVO();
		ResponseDVO responseDVO = null;
		AbstractDVO abstractDVO = new AbstractDVO();
		try{
			m_bProdVolBtnClicked = m_bProdVolBtnClicked ? true : calledFrom.equals("PROD_VOL_BTN");
			/*doesMTOExsitsInRemovedList() method checks whether the MTO being removed is present in the prod vol list.
			 * based on which the Prod Vol data table needs to be populated.
			 */
			if(m_bProdVolBtnClicked){
				
				//Clearing of the filter as these filters are not required for gettinh the prod vol.
				if(!Utility.isStringNullOrEmpty(m_strPriorEvent) || !Utility.isStringNullOrEmpty(m_strProduct) || !Utility.isStringNullOrEmpty(m_strVehicle)){
					m_strPriorEvent="";
					m_strProduct="";
					m_strVehicle="";
				}
				StringBuffer m_strMonthList = new StringBuffer();
				m_strMonthList = getPreviousMonthsList();
				
				
				abstractDVO.setObject(prepareRequestDVOForProdVol());
				requestDVO.setM_abstractDVO(abstractDVO);
				
				//get the final list to be displayed on the screen.
				responseDVO = eventCreationService.getProdVolumeApplicationList(requestDVO);
				hashMapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
				hMap = hashMapDVO.getM_hmpMap();
				setM_lAvailableProdVolRequestedApplList((List<RequestedApplicationDVO>) hMap.get(ApplicationConstantsIF.HMAP_KEY.REQUESTED_APP_PROD_VOL_APPL));
				Collections.sort(m_lAvailableProdVolRequestedApplList, RequestedApplicationDVO.COMPARE_BY_MODEL_AND_TYPE);
				if(null!=m_lAvailableProdVolRequestedApplList && m_lAvailableProdVolRequestedApplList.size()>0)
					m_bClearButtonClicked = false;
				
				//Clearing of the Available Application Grid.
				if(null!=m_lAvailableRequestedApplList)
					m_lAvailableRequestedApplList.clear();
				if(null!=m_lRequestedApplSelectedDVOList)
					m_lRequestedApplSelectedDVOList.clear();
				if(null!=m_lAvailableRequestedApplListFltr)
					m_lAvailableRequestedApplListFltr.clear();
				resetDataGrid("reqAppFormId:selectedApps");
				
				if(null!=m_lAvailableProdVolRequestedApplListFltr && !m_lAvailableProdVolRequestedApplListFltr.isEmpty()){
		    		m_lAvailableProdVolRequestedApplListFltr.clear();
		    	}
				RequestContext.getCurrentInstance().execute("PF('prodVolAppsWV').clearFilters()");
				resetDataGrid("reqAppFormId:prodVolApps");
				
				if(m_bProdVolValidated){
					RequestContext.getCurrentInstance().execute("PF('confirmDialogValidateProdVol').hide();");
				}
				m_bProdVolBtnClicked=false;//resetting it to false
			}
		    
		} catch (ApplicationException applException) {
			handleApplicationException(applException, "reqAppFormId:messages");
		} catch (Exception exception){
			handleSystemException(exception, "reqAppFormId:messages");
		}
	    logger.debug("\n Exiting method - getGetProdVolumeApplicationList() in CreateEventBackingBean");
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method is used to prepare request hashmap for prod vol
	 * @return
	 */
	private LinkedHashMap<String,String> prepareRequestDVOForProdVol(){
		LinkedHashMap<String,String> requestMap = new LinkedHashMap<String, String>();
		requestMap.put("EVENT_NAME",getM_strEventName());
		requestMap.put("EVENT_REV",String.valueOf(getM_nEventRevision()));
		
		if("BUCE".equals(m_strEventType) && m_bLoaded){
			requestMap.put("MAIN_EVENT_TYPE",m_strEventType);
			requestMap.put("IS_EVENT_LOADED",m_bLoaded ? "TRUE" : "FALSE");
		} else if("MPCE".equals(m_strEventType) && !getM_strEventName().contains("E2")) {
			StringBuffer m_strMonthList = new StringBuffer();
			m_strMonthList = getPreviousMonthsList();
			requestMap.put("MAIN_EVENT_TYPE",m_strEventType);
			requestMap.put("KI_YEAR", 
					String.valueOf(convertYearMonthToKIYear(Integer.parseInt(getM_strEventName().substring(0, 4)),Integer.parseInt(getM_strEventName().substring(4, 6))))+"KI");
			requestMap.put("MODEL_YEAR",getM_strEventName().substring(0, 4));
			requestMap.put("PREVIOUS_MONTH","0"+String.valueOf((Integer.parseInt(getM_strEventName().substring(4, 6))-1)));
			requestMap.put("CURRENT_MONTH","0"+String.valueOf((Integer.parseInt(getM_strEventName().substring(4, 6)))));
			requestMap.put("EVENT_NAME",getM_strEventName());
			requestMap.put("EVENT_NAME",getM_strEventName());
			requestMap.put("EVENT_TYPE",getM_strEventName().substring(6, 9));
			requestMap.put("EVENT_REV",String.valueOf(getM_nEventRevision()));
			requestMap.put("LIST_OF_PREVIOUS_MONTH",String.valueOf(m_strMonthList));
			requestMap.put("BUDGET_TIMING",getBudgetTiming(Integer.parseInt(getM_strEventName().substring(4, 6))));//fetch budget timing based on the event month.
			requestMap.put("LIST_OF_FUTURE_BUDGET_MONTH",String.valueOf(getFutureMonthsList()));//setting future months of budget timing, in order to fetch Models(MTOs)
			requestMap.put("LIST_OF_FUTURE_BUDGET_MONTH_KITOKI",String.valueOf(getBudgetFutureMonthsList()));//setting future months of budget timing, this will exclude current and current plus 1
			if(m_lSelectedPartEventList!=null && !m_lSelectedPartEventList.isEmpty()){
				requestMap.put("PART_EVENT_SOURCE_EVENT_NAME",m_lSelectedPartEventList.get(0).getM_strPriorEventName());//m_SelectedPartEventSourceDVO.getM_strPriorEventName()
				requestMap.put("PART_EVENT_SOURCE_EVENT_REV",String.valueOf(m_lSelectedPartEventList.get(0).getM_nPriorEventRevision()));//m_SelectedPartEventSourceDVO.getM_nPriorEventRevision()
			}
			
		}
		
		if(m_bProdVolBtnClicked){
			requestMap.put("TARGET_PLANT",m_strPlantTarget);
			requestMap.put("MODEL_YEAR",m_strModelYear);
			requestMap.put("MODEL",m_strReqAppModel);
			requestMap.put("MODEL_TYPE",m_strType);
			requestMap.put("MODEL_OPTION",m_strOption);
		}
		
		return requestMap;
	}
	
	/**
	 * This method checks whether the MTO being removed is present in the prod vol list.
	 * @param prodVolList
	 * @return
	 */
	private boolean doesMTOExsitsInRemovedList(List<RequestedApplicationDVO> prodVolList){
		logger.debug("\n Entering method - doesMTOExsitsInRemovedList() in CreateEventBackingBean");
		
		
		if(null != m_lRequestedApplToRemoveSelectedDVOList && !m_lRequestedApplToRemoveSelectedDVOList.isEmpty() 
				&& null != prodVolList && !prodVolList.isEmpty()) {
			for(RequestedApplicationDVO reqRemovedMTO : m_lRequestedApplToRemoveSelectedDVOList) {
				for(RequestedApplicationDVO prodVolMTO : prodVolList ) {
					if(reqRemovedMTO.getM_strPlant().equalsIgnoreCase(prodVolMTO.getM_strPlant())
							&& reqRemovedMTO.getM_strModel().equalsIgnoreCase(prodVolMTO.getM_strModel())
							&& reqRemovedMTO.getM_strMTCType().equalsIgnoreCase(prodVolMTO.getM_strMTCType())
							&& reqRemovedMTO.getM_strMTCOption().equalsIgnoreCase(prodVolMTO.getM_strMTCOption())
							&& reqRemovedMTO.getM_strPartColorCode().equalsIgnoreCase(prodVolMTO.getM_strPartColorCode()) ) {
						return true;
						}
					}
				}
			}
		
		logger.debug("\n Exiting method - doesMTOExsitsInRemovedList() in CreateEventBackingBean");
		return false;
	}
	
	private boolean valideteRequestedAppSearch(){
		
			if(Utility.isStringNullOrEmpty(m_strPriorEvent) && Utility.isStringNullOrEmpty(m_strModelYear)){
				addMessage(FacesMessage.SEVERITY_WARN, "Either of Prior Event Or model Year Should be Entered", null, MESSAGE_ID_REQUESTED_APPLICATION);
				return false;
			}
			if(!Utility.isStringNullOrEmpty(m_strModelYear)){
				if(Utility.isStringNullOrEmpty(m_strProduct)){
					addMessage(FacesMessage.SEVERITY_WARN, "Product Group Code Should Be Entered", null, MESSAGE_ID_REQUESTED_APPLICATION);
					return false;
				}
				if(Utility.isStringNullOrEmpty(m_strVehicle)){
					addMessage(FacesMessage.SEVERITY_WARN, "Vehicle Code Should Be Entered", null, MESSAGE_ID_REQUESTED_APPLICATION);
					return false;
				}
				
			}
			if(!Utility.isStringNullOrEmpty(m_strPriorEvent) && !Utility.isStringNullOrEmpty(m_strModelYear)){
				addMessage(FacesMessage.SEVERITY_WARN, "Either Of Prior Event Or Model Year Should Be Entered Not Both !", null, MESSAGE_ID_REQUESTED_APPLICATION);
				return false;
			}
			
		return true;
	}
	

	public String addPartSource(){
		RequestDVO requestDVO = new RequestDVO();
		ResponseDVO responseDVO = null;
		boolean b_RecordAlreadyExist = false;
		if(null!=m_strPartSource && m_strPartSource.equals("PC") && m_lSelectedPartEventList.size()> 0){
			addMessage(FacesMessage.SEVERITY_WARN, "Can only specify one Part Source Event for copy as is", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}else{
			/**
			 * Project Id: PR03601 CART 2 Phase 2.
			 * Removed Add/Remove functionality from Investment and Cost source tab.
			 * Events can be added/removed from only part source tab; and only one event can be added.
			 */
			if(null!=m_lSelectedPartEventList && m_lSelectedPartEventList.size()> 0){
				addMessage(FacesMessage.SEVERITY_WARN, "Only one event can be added.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			} else {
				//Project Id: PR03601 CART 2 Phase 2 - On Add of Event in Part Source Tab same shall 
				//be by default selected on Cost Source and Investment Source Tabs.
				setM_SAvailableCostEventSourceDVO(m_SAvailablePartEventSourceDVO);
				setM_SAvailableInvestmentEventSourceDVO(m_SAvailablePartEventSourceDVO);
				
				m_SAvailablePartEventSourceDVO.setM_nEventRevision(m_nEventRevision);
				m_SAvailablePartEventSourceDVO.setM_strEventName(m_strEventName);
				m_SAvailablePartEventSourceDVO.setM_nSeqNumber(1);
				m_SAvailablePartEventSourceDVO.setM_strEventSourceCode("P");
				m_SAvailablePartEventSourceDVO.setM_strPriorCostCatCode("");
				requestDVO.setM_abstractDVO(m_SAvailablePartEventSourceDVO);
				requestDVO.setM_userInfoDVO(getM_userInfoDVO());
				try {
					responseDVO = eventCreationService.addPartSource(requestDVO);
					HashMapDVO outDVO = (HashMapDVO)responseDVO.getM_abstractDVO();
					m_lSelectedPartEventList = (ArrayList)outDVO.getM_hmpMap().get("selectedPartEventList");
					b_RecordAlreadyExist = (Boolean)outDVO.getM_hmpMap().get("b_RecordAlreadyExist");
					
					//Project Id: PR03601 CART 2 Phase 2: Check for handling existing records.
					if(b_RecordAlreadyExist){
						addMessage(FacesMessage.SEVERITY_WARN, "The Part Source Event you trying to add is already added.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					} else {
						m_SAvailablePartEventSourceDVO = null;
						if(null!= m_lAvailablePartEventList && m_lAvailablePartEventList.size()>0){
							m_SAvailablePartEventSourceDVO = m_lAvailablePartEventList.get(0);
						}
						if(null!= m_lSelectedPartEventList && m_lSelectedPartEventList.size()>0){
							m_SelectedPartEventSourceDVO = m_lSelectedPartEventList.get(0);
						}
					}
					//Project Id: PR03601 CART 2 Phase 2 - On Add of Event in Part Source Tab same shall 
					//be by default selected on Cost Source and Investment Source Tabs.
					addCostSource();
					addInvestmentSource();
				} catch (ApplicationException applicationException) {
					// TODO Auto-generated catch block
					handleApplicationException(applicationException,MESSAGE_ID_CREATE_EVENT_DETAILS);
				}
			}
		}
		return null;
	}
	public String deletePartSource(){
		try {
			deleteSource("P");
			/**
			 * Project Id: PR03601 CART 2 Phase 2.
			 * Removed Add/Remove functionality from Investment and Cost source tab.
			 * Events can be added/removed from only part source tab; and only one event can be added.
			 */
			deleteSource("C");
			deleteSource("I");
			setM_strBeginDate(null);
			setM_strEndDate(null);
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}catch(Exception ex){
			handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return null;
	}
	
	public void addCostSource(){
		RequestDVO requestDVO = new RequestDVO();
		ResponseDVO responseDVO = null;
		boolean b_RecordAlreadyExist = false;
		
		m_SAvailableCostEventSourceDVO.setM_nEventRevision(m_nEventRevision);
		m_SAvailableCostEventSourceDVO.setM_strEventName(m_strEventName);
		m_SAvailableCostEventSourceDVO.setM_nSeqNumber(1);
		m_SAvailableCostEventSourceDVO.setM_strEventSourceCode("C");
		if(m_bCostCategSelectionFlag){
			m_SAvailableCostEventSourceDVO.setM_strPriorCostCatCode(m_strCostCategCode);
		}else{
			m_SAvailableCostEventSourceDVO.setM_strPriorCostCatCode("");
		}
		requestDVO.setM_abstractDVO(m_SAvailableCostEventSourceDVO);
		requestDVO.setM_userInfoDVO(getM_userInfoDVO());
		try {
			if (m_strEventType.trim().equals("BUCE")){
				responseDVO = eventCreationService.addCostSourceBudgetEvent(requestDVO);
			}else{
			responseDVO = eventCreationService.addCostSource(requestDVO);
			}
			HashMapDVO outDVO = (HashMapDVO)responseDVO.getM_abstractDVO();
			m_lSelectedCostEventList = (ArrayList)outDVO.getM_hmpMap().get("selectedCostEventList");
			b_RecordAlreadyExist = (Boolean)outDVO.getM_hmpMap().get("b_RecordAlreadyExist");
			
			//Project Id: PR03601 CART 2 Phase 2: Check for handling existing records.
			if(b_RecordAlreadyExist){
				addMessage(FacesMessage.SEVERITY_WARN, "The Cost Source Event you trying to add is already added.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			} else {
				if (!m_strEventType.trim().equals("BUCE")){
					//Project Id: PR03601 CART 2 Phase 2: setting the Begin and end date
					if(m_lSelectedCostEventList.size()==1){//Special Logic-if user selects multiple events then blank the Begin and end dates and let user enter the dates manually.
						//call to fetch the begin date
						responseDVO = null;
						requestDVO = instantiateRequestDVO();
						requestDVO.setM_abstractDVO(m_SAvailableCostEventSourceDVO);					
						setM_strBeginDate(eventCreationService.compareEventEndDateDailyCostLoadDate(requestDVO));
						SimpleDateFormat dateFormat = new SimpleDateFormat ("yyyy-MM-dd HH:mm:ss");
						SimpleDateFormat cDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						cDate.setTimeZone(TimeZone.getTimeZone("EST5EDT"));
						cDate.setTimeZone(TimeZone.getTimeZone("EST5EDT"));
						Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("EST5EDT"));
						calendar.set(Calendar.HOUR_OF_DAY, 23);
						calendar.set(Calendar.MINUTE, 0);
						calendar.set(Calendar.SECOND, 0);
						calendar.set(Calendar.MILLISECOND, 0);
						Date endDate = calendar.getTime();					
						String ccDate = cDate.format(endDate);
						setM_strEndDate(ccDate);
					} else {
						setM_strBeginDate(null);
						setM_strEndDate(null);
					}
				}
				
				m_SAvailableCostEventSourceDVO = null;
				
				if(null!= m_lAvailableCostEventList && m_lAvailableCostEventList.size()>0){
					m_SAvailableCostEventSourceDVO = m_lAvailableCostEventList.get(0);
				}
				if(null!= m_lSelectedCostEventList && m_lSelectedCostEventList.size()>0){
					m_SelectedCostEventSourceDVO = m_lSelectedCostEventList.get(0);
				}
			}
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}catch(Exception ex){
			handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		
		m_bCostCategDlgOpenFlag = false;
	
		
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method is invoked on click of Add button/Double click of record on the EventDetails screen -> Cost Source - New Model Tab.
	 */
	public void addCostSourceNewModel(){
		RequestDVO requestDVO = new RequestDVO();
		ResponseDVO responseDVO = null;
		boolean b_RecordAlreadyExist = false;
		
			m_SCostNewModelEventSourceDVO.setM_nEventRevision(m_nEventRevision);
			m_SCostNewModelEventSourceDVO.setM_strEventName(m_strEventName);
			m_SCostNewModelEventSourceDVO.setM_nSeqNumber(1);
			m_SCostNewModelEventSourceDVO.setM_strEventSourceCode(ApplicationConstantsIF.APP_CONSTANTS.EVENT_SOURCE_CODE_NEW_MODEL);
			if(m_bCostCategSelectionFlag){
				m_SCostNewModelEventSourceDVO.setM_strPriorCostCatCode(m_strCostCategCode);
			}else{
				m_SCostNewModelEventSourceDVO.setM_strPriorCostCatCode("");
			}
			requestDVO.setM_abstractDVO(m_SCostNewModelEventSourceDVO);
			requestDVO.setM_userInfoDVO(getM_userInfoDVO());
			try {
				responseDVO = eventCreationService.addCostSourceNewModel(requestDVO);
				HashMapDVO outDVO = (HashMapDVO)responseDVO.getM_abstractDVO();
				m_lSelectedCostSourceNewModelEventList = (ArrayList)outDVO.getM_hmpMap().get("selectedCostSourceNewModelEventList");
				b_RecordAlreadyExist = (Boolean)outDVO.getM_hmpMap().get("b_RecordAlreadyExist");
				
				//Project Id: PR03601 CART 2 Phase 2: Check for handling existing records.
				if(b_RecordAlreadyExist){
					addMessage(FacesMessage.SEVERITY_WARN, "The Cost Source New Model Event you trying to add is already added.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
				} else {
					m_SCostNewModelEventSourceDVO = null;
					
					
					if(null!= m_lAvailableCostSourceNewModelEventList && m_lAvailableCostSourceNewModelEventList.size()>0){
						m_SCostNewModelEventSourceDVO = m_lAvailableCostSourceNewModelEventList.get(0);
					}
					if(null!= m_lSelectedCostSourceNewModelEventList && m_lSelectedCostSourceNewModelEventList.size()>0){
						m_SelectedCostNewModelEventSourceDVO = m_lSelectedCostSourceNewModelEventList.get(0);
					}
				}
			} catch (ApplicationException e) {
				handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
			}catch(Exception ex){
				handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
			}
			
			m_bCostCategDlgOpenFlag = false;
		
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method is invoked on click of Remove button/Double click of record on the EventDetails screen -> Cost Source - New Model Tab.
	 */
	public String deleteCostSourceNewModel(){
		try {
			deleteSource(ApplicationConstantsIF.APP_CONSTANTS.EVENT_SOURCE_CODE_NEW_MODEL);
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}catch(Exception ex){
			handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return null;
	}
	
	public void scheduleLoad(){
		addMessage(FacesMessage.SEVERITY_INFO, "Please use New Reporting Subsystem to Schedule Load", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
	}
	
	public void selectCostCategCodeDlgClose(CloseEvent event) {
		m_bCostCategSelectionFlag = false;
		addCostSource();
		RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView:selectedeventscost");
    }
	public void addEditCostChangeReasonDlgClose(CloseEvent event) {
		m_bCostChangeAddFlag = true;
		try {
			getCostChangeReasonList();
			RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView:costChangeReasonDT");
		}  catch(ApplicationException ex){
			handleApplicationException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		} catch(Exception ex){
			handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		
    }
	

	public String deleteCostSource(){
		try {
			deleteSource("C");
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}catch(Exception ex){
			handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return null;
	}
	public String addInvestmentSource(){
		RequestDVO requestDVO = new RequestDVO();
		ResponseDVO responseDVO = null;
		boolean b_RecordAlreadyExist = false;
		m_SAvailableInvestmentEventSourceDVO.setM_nEventRevision(m_nEventRevision);
		m_SAvailableInvestmentEventSourceDVO.setM_strEventName(m_strEventName);
		m_SAvailableInvestmentEventSourceDVO.setM_nSeqNumber(1);
		m_SAvailableInvestmentEventSourceDVO.setM_strEventSourceCode("I");
		m_SAvailableInvestmentEventSourceDVO.setM_strPriorCostCatCode("");
		requestDVO.setM_abstractDVO(m_SAvailableInvestmentEventSourceDVO);
		requestDVO.setM_userInfoDVO(getM_userInfoDVO());
		try {
			responseDVO = eventCreationService.addInvestmentSource(requestDVO);
			HashMapDVO outDVO = (HashMapDVO)responseDVO.getM_abstractDVO();
			m_lSelectedInvestmentEventList = (ArrayList)outDVO.getM_hmpMap().get("selectedInvestmentEventList");
			b_RecordAlreadyExist = (Boolean)outDVO.getM_hmpMap().get("b_RecordAlreadyExist");
			
			//Project Id: PR03601 CART 2 Phase 2: Check for handling existing records.
			if(b_RecordAlreadyExist){
				addMessage(FacesMessage.SEVERITY_WARN, "The Investment Source Event you trying to add is already added.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			} else {
				m_SAvailableInvestmentEventSourceDVO = null;
				if(null!= m_lAvailableInvestmentEventList && m_lAvailableInvestmentEventList.size()>0){
					m_SAvailableInvestmentEventSourceDVO = m_lAvailableInvestmentEventList.get(0);
				}
				if(null!= m_lSelectedInvestmentEventList && m_lSelectedInvestmentEventList.size()>0){
					m_SelectedInvestmentEventSourceDVO = m_lSelectedInvestmentEventList.get(0);
				}
			}
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}catch(Exception ex){
			handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		
		return null;
	}
	public String deleteInvestmentSource(){
		try {
			deleteSource("I");
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}catch(Exception ex){
			handleSystemException(ex, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return null;
	}
	
	private void deleteSource(String strEventSourceCode) throws ApplicationException{
		RequestDVO requestDVO = new RequestDVO();
		
		if(strEventSourceCode.equals(ApplicationConstantsIF.APP_CONSTANTS.EVENT_SOURCE_CODE_NEW_MODEL)){
			if(null!=m_SelectedCostNewModelEventSourceDVO){
				SourceDVO sourceDVO = new SourceDVO();
				sourceDVO.setM_nEventRevision(m_nEventRevision);
				sourceDVO.setM_strEventName(m_strEventName);
				sourceDVO.setM_nPriorEventRevision(m_SelectedCostNewModelEventSourceDVO.getM_nPriorEventRevision());
				sourceDVO.setM_strPriorEventName(m_SelectedCostNewModelEventSourceDVO.getM_strPriorEventName());
				sourceDVO.setM_nSeqNumber(1);
				sourceDVO.setM_strEventSourceCode(strEventSourceCode);
				requestDVO.setM_abstractDVO(sourceDVO);
				eventCreationService.deleteCostSourceNewModel(requestDVO);
				
				EventDVO eventDVO = new EventDVO();
				eventDVO.setM_strEventName(null!= m_strEventName ?m_strEventName.toUpperCase() : m_strEventName );
				eventDVO.setM_nEventRevision(m_nEventRevision);
				eventDVO.setM_strEventDesc(null!=m_strEventDesc ? m_strEventDesc.toUpperCase() : m_strEventDesc);
				eventDVO.setM_strEventType(m_strEventType);
				eventDVO.setM_strMassProdCustomID(m_strMassProdCustomID);
				requestDVO = new RequestDVO();
				requestDVO.setM_abstractDVO(eventDVO);
				setM_lSelectedCostSourceNewModelEventList(eventCreationService.getSelectedCostSourceNewModelEventList(requestDVO));
				if(null!=m_lSelectedCostSourceNewModelEventList && !m_lSelectedCostSourceNewModelEventList.isEmpty())
					setM_SelectedCostNewModelEventSourceDVO(m_lSelectedCostSourceNewModelEventList.get(0));
			} else{
				
			}
		} else {
			SourceDVO sourceDVO = new SourceDVO();
			sourceDVO.setM_nEventRevision(m_nEventRevision);
			sourceDVO.setM_strEventName(m_strEventName);
			sourceDVO.setM_nSeqNumber(1);
			if(m_strEventType.trim().equals("BUCE")){
				sourceDVO.setM_strEventSourceCode("A");
				sourceDVO.setM_strEventType(m_strEventType);
				sourceDVO.setM_nPriorEventRevision(m_SelectedCostEventSourceDVO.getM_nPriorEventRevision());
				sourceDVO.setM_strPriorEventName(m_SelectedCostEventSourceDVO.getM_strPriorEventName());
			}else{
				sourceDVO.setM_strEventSourceCode(strEventSourceCode);
			}
			requestDVO.setM_abstractDVO(sourceDVO);
			eventCreationService.deleteSource(requestDVO);
			if(strEventSourceCode.equals("P")){
				m_lSelectedPartEventList.clear();
			}else if(strEventSourceCode.equals("C") || m_strEventType.trim().equals("BUCE")){
				EventDVO eventDVO = new EventDVO();
				eventDVO.setM_strEventName(null!= m_strEventName ?m_strEventName.toUpperCase() : m_strEventName );
				eventDVO.setM_nEventRevision(m_nEventRevision);
				eventDVO.setM_strEventDesc(null!=m_strEventDesc ? m_strEventDesc.toUpperCase() : m_strEventDesc);
				eventDVO.setM_strEventType(m_strEventType);
				requestDVO = new RequestDVO();
				requestDVO.setM_abstractDVO(eventDVO);
				setM_lSelectedCostEventList(eventCreationService.getSelectedCostSourceActToBudEventList(requestDVO));
				if(null!= m_lSelectedCostEventList && m_lSelectedCostEventList.size()>0){
					m_SelectedCostEventSourceDVO = m_lSelectedCostEventList.get(0);
				}

			}else if(strEventSourceCode.equals("I")){
				m_lSelectedInvestmentEventList.clear();
			}
		}
	}
	public String openApplicationDetails(){
		//check if list has one record if multiple then display message to user to select only one record.
		if(!m_bRequestedApplicationLoadScreen){
			if(null==m_RequestedApplDetailsDVO || null == m_lRequestedApplList || m_lRequestedApplList.size()==0) {
				addMessage(FacesMessage.SEVERITY_WARN, "Please select a record", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
				return null;
			}
		}else{
			if(null == m_lAvailableRequestedApplFinalList || m_lAvailableRequestedApplFinalList.size()==0 || null == m_RequestedApplFinalDVO) {
				addMessage(FacesMessage.SEVERITY_WARN, "Please select a record", null, MESSAGE_ID_REQUESTED_APPLICATION);
				return null;
			}
		}
		
		if(null!=m_lRequestedApplToDeleteSelectedDVOList && m_lRequestedApplToDeleteSelectedDVOList.size()>1)
		{
			addMessage(FacesMessage.SEVERITY_WARN, "Please select a single record to view details", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			return null;
		}
		
		if(null!=m_lRequestedApplToRemoveSelectedDVOList && m_lRequestedApplToRemoveSelectedDVOList.size()>1)
		{
			addMessage(FacesMessage.SEVERITY_WARN, "Please select a single record to view details", null, MESSAGE_ID_REQUESTED_APPLICATION);
			return null;
		}
		
		m_bApplicationEditFlag = true;
		try {
			populateAppAddEditDropDown();
			assignAppAddEditValues(m_bApplicationEditFlag);
		} catch (ApplicationException e) {
			if(m_bRequestedApplicationLoadScreen){
				handleApplicationException(e,MESSAGE_ID_REQUESTED_APPLICATION);
			}else{
				handleApplicationException(e,MESSAGE_ID_CREATE_EVENT_DETAILS);
			}
			
		}catch(Exception ex){
			if(m_bRequestedApplicationLoadScreen){
				handleSystemException(ex,MESSAGE_ID_REQUESTED_APPLICATION);
			}else{
				handleSystemException(ex,MESSAGE_ID_CREATE_EVENT_DETAILS);
			}
		}
		
		return "application?faces-redirect=true";
		
		
	}
	

	private void assignAppAddEditValues(boolean bApplicationEditFlag){
		if(!m_bApplicationDeleteFlag){
		if(bApplicationEditFlag){
			m_strPrevTGTPTCode =  m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strPrevTGTPTCode() : m_RequestedApplDetailsDVO.getM_strPrevTGTPTCode();
			m_strPrevTGTModCode = m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strPrevTGTModCode() :  m_RequestedApplDetailsDVO.getM_strPrevTGTModCode();
			m_strPrevMTCType = m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strPrevMTCType() :  m_RequestedApplDetailsDVO.getM_strPrevMTCType();
			m_strPrevMTCOption = m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strPrevMTCOption() :  m_RequestedApplDetailsDVO.getM_strPrevMTCOption();
			m_strPrevPTColorCode = m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strPrevPTColorCode() :  m_RequestedApplDetailsDVO.getM_strPrevPTColorCode();
			
			m_strPlantTarget = m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strPlant() :  m_RequestedApplDetailsDVO.getM_strPlant();
			m_strReqAppModel = m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strModel() : m_RequestedApplDetailsDVO.getM_strModel();
			m_strType = m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strMTCType() : m_RequestedApplDetailsDVO.getM_strMTCType();
			m_strOption =  m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strMTCOption() : m_RequestedApplDetailsDVO.getM_strMTCOption();
			m_strColor =  m_bRequestedApplicationLoadScreen ? m_RequestedApplFinalDVO.getM_strPartColorCode() : m_RequestedApplDetailsDVO.getM_strPartColorCode();
		}else{
			m_strPrevTGTPTCode =  ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
			m_strPrevTGTModCode =  ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
			m_strPrevMTCType =  ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
			m_strPrevMTCOption =  ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
			m_strPrevPTColorCode =  ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
			
			m_strPlantTarget = ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
			m_strReqAppModel = ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
			m_strType = ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
			m_strOption =  ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
			m_strColor =  ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
		}
		}else{
			m_strPlantTarget = m_RequestedApplDetailsDVO.getM_strPlant();
			m_strReqAppModel = m_RequestedApplDetailsDVO.getM_strModel();
			m_strType = m_RequestedApplDetailsDVO.getM_strMTCType();
			m_strOption =  m_RequestedApplDetailsDVO.getM_strMTCOption();
			m_strColor =  m_RequestedApplDetailsDVO.getM_strPartColorCode();
		}
		
		m_RequestedApplicationDVO = new RequestedApplicationDVO();
		m_RequestedApplicationDVO.setM_strPlantTarget(m_strPlantTarget);
		m_RequestedApplicationDVO.setM_strReqAppModel(m_strReqAppModel);
		m_RequestedApplicationDVO.setM_strType(m_strType);
		m_RequestedApplicationDVO.setM_strOption(m_strOption);
		m_RequestedApplicationDVO.setM_strPartColorCode(m_strColor);
	}
	public void onTabChange(TabChangeEvent event) {
        m_bCostCategSelectionFlag = false;
	}
	
	/**
	 * This method is called on click of Add All button on Requested Applications screen.
	 */
	public void addAllAppValidation(){
		if((m_lAvailableRequestedApplList==null || m_lAvailableRequestedApplList.isEmpty()) && 
				(m_lAvailableProdVolRequestedApplList==null || m_lAvailableProdVolRequestedApplList.isEmpty())){
			addMessage(FacesMessage.SEVERITY_WARN, "No Applications to Add.", null, MESSAGE_ID_REQUESTED_APPLICATION);
			return;
		}
		
		if((null!=m_lRequestedApplSelectedDVOList && !m_lRequestedApplSelectedDVOList.isEmpty()) || 
				(null!=m_lProdVolRequestedApplSelectedDVOList && !m_lProdVolRequestedApplSelectedDVOList.isEmpty())){
			RequestContext.getCurrentInstance().execute("PF('confirmDialogAddAllSelectedReqAppl').show();");
			return;
		}
		
		RequestContext.getCurrentInstance().execute("PF('confirmDialogAddAllReqAppl').show();");
	}
	
	/**
	 * This method used to Add of applications from Available and Available (Prod Vol).
	 * 1. Add all from both Available and Available (Prod Vol) list.
	 * 2. Add all from both filtered Available and filtered Available (Prod Vol) list.
	 * @return
	 */
	public String addAllApp(){
		
		boolean isApplicationListPresent = (m_lAvailableRequestedApplList!=null && m_lAvailableRequestedApplList.size()>0) || 
								(m_lAvailableProdVolRequestedApplList!=null && m_lAvailableProdVolRequestedApplList.size()>0) ? true : false;
		if(isApplicationListPresent){
			try {
				RequestDVO requestDVO = instantiateRequestDVO();
				RequestedApplicationDVO requestedApplicationDVO = new RequestedApplicationDVO();
				requestedApplicationDVO.setM_strPriorEvent(m_strPriorEvent);
				requestedApplicationDVO.setM_strPlant(m_strPlantTarget);
				requestedApplicationDVO.setM_strModelYear(m_strModelYear);
				requestedApplicationDVO.setM_strProduct(m_strProduct);
				requestedApplicationDVO.setM_strVehicle(m_strVehicle);
				requestedApplicationDVO.setM_strReqAppModel(m_strReqAppModel);
				requestedApplicationDVO.setM_strType(m_strType);
				requestedApplicationDVO.setM_strOption(m_strOption);
				requestedApplicationDVO.setM_strEventName(m_strEventName);
				requestedApplicationDVO.setM_nRevision(m_nEventRevision);
				
			    if(null != m_strPriorEvent && !ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE.equals(m_strPriorEvent)){
			    	int strPriorEventRev = Integer.parseInt(((LinkedHashMap)(m_hmpPriorEvent.get(m_strPriorEvent))).
			    	get(ApplicationConstantsIF.APP_CONSTANTS.EVENT_REV_NO_COLUMN).toString());
			    	requestedApplicationDVO.setM_nPriorEventRevision(strPriorEventRev);
			    }
			    requestDVO.setM_abstractDVO(requestedApplicationDVO);
			    
			    /* Code Block below - Logic to handle Add All functionality.
			     * in case filter than add all filtered records else Add all.
			     */
			    if(m_lAvailableRequestedApplListFltr!=null && !m_lAvailableRequestedApplListFltr.isEmpty()){
			    	addAllFilteredApplications(requestDVO, m_lAvailableRequestedApplListFltr);
			    	m_lAvailableRequestedApplListFltr.clear();
			    	RequestContext.getCurrentInstance().execute("PF('selectedeventsAvailableApps').clearFilters()");
			    } else if(m_lAvailableRequestedApplList!=null && !m_lAvailableRequestedApplList.isEmpty()){
			    	addAllApplications(requestDVO);
			    } else if(null!=m_lAvailableProdVolRequestedApplListFltr && !m_lAvailableProdVolRequestedApplListFltr.isEmpty()){
			    	addAllFilteredApplications(requestDVO, m_lAvailableProdVolRequestedApplListFltr);
			    	if(null!=m_lAvailableProdVolRequestedApplList && !m_lAvailableProdVolRequestedApplList.isEmpty())
			    		m_lAvailableProdVolRequestedApplList.removeAll(m_lAvailableProdVolRequestedApplListFltr);
			    	m_lAvailableProdVolRequestedApplListFltr.clear();
			    	//resetDataGrid("reqAppFormId:prodVolApps");//resetting the grid in order to remove filters applied
			    	RequestContext.getCurrentInstance().update("reqAppFormId:prodVolApps");
			    } else if(null!=m_lAvailableProdVolRequestedApplList && !m_lAvailableProdVolRequestedApplList.isEmpty()){
			    	addAllApplications(requestDVO);
			    	if(null!=m_lAvailableProdVolRequestedApplListFltr && !m_lAvailableProdVolRequestedApplListFltr.isEmpty()){
			    		m_lAvailableProdVolRequestedApplListFltr.clear();
			    		RequestContext.getCurrentInstance().execute("PF('prodVolApps').clearFilters()");
			    	}
			    		
			    	m_lAvailableProdVolRequestedApplList.clear();
			    	//resetDataGrid("reqAppFormId:prodVolApps");//resetting the grid in order to remove filters applied
			    	RequestContext.getCurrentInstance().update("reqAppFormId:prodVolApps");
			    }
				
				ResponseDVO responseDVO = null;
				requestDVO = instantiateRequestDVO();
				AbstractDVO abstractDVO = new AbstractDVO();
				abstractDVO.setObject(prepareRequestDVOForProdVol());
				requestDVO.setM_abstractDVO(abstractDVO);	
				responseDVO = eventCreationService.getSelectedRequestedApplicationDetails(requestDVO);
				ListDVO listDVO = (ListDVO)responseDVO.getM_abstractDVO();
				m_lAvailableRequestedApplFinalList = (ArrayList)listDVO.getList();
				
				if(null!=m_lAvailableRequestedApplFinalList && m_lAvailableRequestedApplFinalList.size()>0){
					m_RequestedApplFinalDVO = m_lAvailableRequestedApplFinalList.get(0);
				}
				
				
				requestDVO = new RequestDVO();
				requestedApplicationDVO = new RequestedApplicationDVO();
				requestedApplicationDVO.setM_strPriorEvent(m_strPriorEvent);
				requestedApplicationDVO.setM_strPlant(m_strPlantTarget);
				requestedApplicationDVO.setM_strModelYear(m_strModelYear);
				requestedApplicationDVO.setM_strProduct(m_strProduct);
				requestedApplicationDVO.setM_strVehicle(m_strVehicle);
				requestedApplicationDVO.setM_strReqAppModel(m_strReqAppModel);
				requestedApplicationDVO.setM_strType(m_strType);
				requestedApplicationDVO.setM_strOption(m_strOption);
				requestedApplicationDVO.setM_strEventName(m_strEventName);
				requestedApplicationDVO.setM_nRevision(m_nEventRevision);
				Date currentdate = new Date();
			    SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
			    String formattedDate = formatter.format(currentdate);
			    requestedApplicationDVO.setM_strTGTProtoBegDate(formattedDate);
			    requestedApplicationDVO.setM_strTGTProtoEndDate(formattedDate);
			    requestedApplicationDVO.setM_strTGTMassBegDate(formattedDate);
			    requestedApplicationDVO.setM_strTGTMassEndDate(formattedDate);
			    if(null != m_strPriorEvent && !ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE.equals(m_strPriorEvent)){
			    	int strPriorEventRev = Integer.parseInt(((LinkedHashMap)(m_hmpPriorEvent.get(m_strPriorEvent))).
			    	get(ApplicationConstantsIF.APP_CONSTANTS.EVENT_REV_NO_COLUMN).toString());
			    	requestedApplicationDVO.setM_nPriorEventRevision(strPriorEventRev);
			    }
			    requestDVO.setM_abstractDVO(requestedApplicationDVO);
				responseDVO = null;
				if(null != m_lAvailableRequestedApplList && (null != m_strPriorEvent || null!=m_strPlantTarget | null!=m_strModelYear || null!=m_strProduct || null!=m_strVehicle || null!=m_strReqAppModel || null!=m_strType || null!=m_strOption)){
					responseDVO = eventCreationService.getGetApplicationList(requestDVO);
					ListDVO listDVOApp = (ListDVO)responseDVO.getM_abstractDVO();
					m_lAvailableRequestedApplList = (ArrayList)listDVOApp.getList();
					//resetDataGrid("reqAppFormId:selectedApps");//resetting the grid in order to remove filters applied
					RequestContext.getCurrentInstance().update("reqAppFormId:selectedApps");
				}
				resetDataGrid("reqAppFormId:selectedeventsAvailableApps");//resetting the grid in order to remove filters applied
				
				
			} catch (ApplicationException e) {
				handleApplicationException(e,MESSAGE_ID_REQUESTED_APPLICATION);
			} catch (Exception exception){
				handleSystemException(exception,MESSAGE_ID_REQUESTED_APPLICATION);
			}
		} else {
			addMessage(FacesMessage.SEVERITY_WARN, "Please have MTOs present in either Available Application or Available Application(Production Volume).", null, MESSAGE_ID_REQUESTED_APPLICATION);
		}
		return null;
	}
	
	private void addApplications(List<RequestedApplicationDVO> lRequestedApplList) throws ApplicationException {
		RequestDVO requestDVO = instantiateRequestDVO();
		ListDVO listDVO = new ListDVO();
		listDVO.setList(lRequestedApplList);
		requestDVO.setM_abstractDVO(listDVO);
		eventCreationService.addApplications(requestDVO);
	}
	private void addAllApplications(RequestDVO requestDVO) throws ApplicationException {
		//Adding all Find Now MTOs (Existing in Phase 1)
		if(m_lAvailableRequestedApplList!=null && m_lAvailableRequestedApplList.size()>0)//Added in Phase 2 in order to avoid DAO hit.
			eventCreationService.addAllApplications(requestDVO);
		
		//Project Id: PR03601 CART 2 Phase 2: Add all Production Volume MTOs.
		if(null!=m_lAvailableProdVolRequestedApplList && !m_lAvailableProdVolRequestedApplList.isEmpty()){
			RequestDVO prodVolRequestDVO = new RequestDVO();
			RequestedApplicationDVO prodVolApplicationDVO; 
			if(m_lAvailableRequestedApplList!=null && m_lAvailableRequestedApplList.size()>0)
				m_lAvailableProdVolRequestedApplList.removeAll(m_lAvailableRequestedApplList);
			List<RequestedApplicationDVO> lProdVolRequestedApplList = new ArrayList<RequestedApplicationDVO>();
			for(RequestedApplicationDVO requestedProdVolApp : m_lAvailableProdVolRequestedApplList){
				prodVolApplicationDVO = new RequestedApplicationDVO();
				prodVolApplicationDVO.setM_strPlant(requestedProdVolApp.getM_strPlant());
				prodVolApplicationDVO.setM_strModel(requestedProdVolApp.getM_strModel());
				prodVolApplicationDVO.setM_strMTCType(requestedProdVolApp.getM_strMTCType());
				prodVolApplicationDVO.setM_strMTCOption(requestedProdVolApp.getM_strMTCOption());
				prodVolApplicationDVO.setM_strPartColorCode(requestedProdVolApp.getM_strPartColorCode());
				prodVolApplicationDVO.setM_strEventName(m_strEventName);
				prodVolApplicationDVO.setM_nRevision(m_nEventRevision);
				
				if(!lProdVolRequestedApplList.contains(prodVolApplicationDVO)){
					lProdVolRequestedApplList.add(prodVolApplicationDVO);
				}
			}
			ListDVO listDVO = new ListDVO();
			listDVO.setList(lProdVolRequestedApplList);
			requestDVO.setM_abstractDVO(listDVO);
			eventCreationService.addApplications(requestDVO);
		}
	}
	
	/**
	 * This method is used to add all the applications that are filtered.
	 * @param requestDVO
	 * @param m_lApplicationListFltrToAdd
	 * @throws ApplicationException
	 */
	private void addAllFilteredApplications(RequestDVO requestDVO, List<RequestedApplicationDVO> m_lApplicationListFltrToAdd) throws ApplicationException {
		RequestedApplicationDVO applicationToAddDVO;
		List<RequestedApplicationDVO> lapplicationToAddList = new ArrayList<RequestedApplicationDVO>();
		if(m_lApplicationListFltrToAdd!=null && m_lApplicationListFltrToAdd.size()>0){
			for(RequestedApplicationDVO requestedProdVolApp : m_lApplicationListFltrToAdd){
				applicationToAddDVO = new RequestedApplicationDVO();
				applicationToAddDVO.setM_strPlant(requestedProdVolApp.getM_strPlant());
				applicationToAddDVO.setM_strModel(requestedProdVolApp.getM_strModel());
				applicationToAddDVO.setM_strMTCType(requestedProdVolApp.getM_strMTCType());
				applicationToAddDVO.setM_strMTCOption(requestedProdVolApp.getM_strMTCOption());
				applicationToAddDVO.setM_strPartColorCode(requestedProdVolApp.getM_strPartColorCode());
				applicationToAddDVO.setM_strEventName(m_strEventName);
				applicationToAddDVO.setM_nRevision(m_nEventRevision);
				lapplicationToAddList.add(applicationToAddDVO);
			}
			ListDVO listDVO = new ListDVO();
			listDVO.setList(lapplicationToAddList);
			requestDVO.setM_abstractDVO(listDVO);
			eventCreationService.addApplications(requestDVO);
		}
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2:
	 * This method has been updated in Phase 2 
	 * 1. In order to implement multiple selection and adding functionalities for Application.
	 * 2. To handle adding of Application from production volume application too.
	 */
	public void addIndividualApp(){
			RequestDVO requestDVO = new RequestDVO();
			RequestedApplicationDVO applicationDVO = null;
			
			
			List<RequestedApplicationDVO> lRequestedApplList = new ArrayList<RequestedApplicationDVO>();
			try {
				if((null!=m_lRequestedApplSelectedDVOList || null!=m_lProdVolRequestedApplSelectedDVOList) 
						&&(!m_lRequestedApplSelectedDVOList.isEmpty() || !m_lProdVolRequestedApplSelectedDVOList.isEmpty())){
					
					for(RequestedApplicationDVO requestedApp : m_lRequestedApplSelectedDVOList){
						applicationDVO = new RequestedApplicationDVO();
						applicationDVO.setM_strPlant(requestedApp.getM_strPlant());
						applicationDVO.setM_strModel(requestedApp.getM_strModel());
						applicationDVO.setM_strMTCType(requestedApp.getM_strMTCType());
						applicationDVO.setM_strMTCOption(requestedApp.getM_strMTCOption());
						applicationDVO.setM_strPartColorCode(requestedApp.getM_strPartColorCode());
						applicationDVO.setM_strEventName(m_strEventName);
						applicationDVO.setM_nRevision(m_nEventRevision);
						
						lRequestedApplList.add(applicationDVO);
					}
					
					for(RequestedApplicationDVO requestedProdVolApp : m_lProdVolRequestedApplSelectedDVOList){
						applicationDVO = new RequestedApplicationDVO();
						applicationDVO.setM_strPlant(requestedProdVolApp.getM_strPlant());
						applicationDVO.setM_strModel(requestedProdVolApp.getM_strModel());
						applicationDVO.setM_strMTCType(requestedProdVolApp.getM_strMTCType());
						applicationDVO.setM_strMTCOption(requestedProdVolApp.getM_strMTCOption());
						applicationDVO.setM_strPartColorCode(requestedProdVolApp.getM_strPartColorCode());
						applicationDVO.setM_strEventName(m_strEventName);
						applicationDVO.setM_nRevision(m_nEventRevision);
						
						if(!lRequestedApplList.contains(applicationDVO)){
							lRequestedApplList.add(applicationDVO);
						}
					}
					
					
					addApplications(lRequestedApplList);
					
					//Remove all the added DVOs from the list. Also do the same for prod volume list. **ListFltr comes into picture when header filter is applied.
					if(null!=m_lRequestedApplSelectedDVOList && null!=m_lAvailableRequestedApplList){
						m_lAvailableRequestedApplList.removeAll(m_lRequestedApplSelectedDVOList);
						if(m_lProdVolRequestedApplSelectedDVOList!=null)
							m_lAvailableRequestedApplList.removeAll(m_lProdVolRequestedApplSelectedDVOList);
						if(m_lAvailableRequestedApplListFltr!=null){
							m_lAvailableRequestedApplListFltr.removeAll(m_lRequestedApplSelectedDVOList);
							if(m_lProdVolRequestedApplSelectedDVOList!=null)
								m_lAvailableRequestedApplListFltr.removeAll(m_lProdVolRequestedApplSelectedDVOList);
						}
					}
					if(null != m_lAvailableRequestedApplList && m_lAvailableRequestedApplList.size()>0){
						//m_RequestedApplSelectedDVO = m_lAvailableRequestedApplList.get(0);cannot have first record selected as we have check box in this case.
						m_bIsReqAppRecAvailable = true;
					}else{
						m_bIsReqAppRecAvailable = false;
					}
					
					if(null!=m_lProdVolRequestedApplSelectedDVOList && null!=m_lAvailableProdVolRequestedApplList){
						m_lAvailableProdVolRequestedApplList.removeAll(m_lProdVolRequestedApplSelectedDVOList);
						if(m_lRequestedApplSelectedDVOList!=null)
							m_lAvailableProdVolRequestedApplList.removeAll(m_lRequestedApplSelectedDVOList);
						
						if(m_lAvailableProdVolRequestedApplListFltr!=null){
							m_lAvailableProdVolRequestedApplListFltr.removeAll(m_lProdVolRequestedApplSelectedDVOList);
							if(m_lRequestedApplSelectedDVOList!=null)
								m_lAvailableProdVolRequestedApplListFltr.removeAll(m_lRequestedApplSelectedDVOList);
						}
						
					}
					
					ResponseDVO responseDVO = null;
					requestDVO = instantiateRequestDVO();
					AbstractDVO abstractDVO = new AbstractDVO();
					abstractDVO.setObject(prepareRequestDVOForProdVol());
					requestDVO.setM_abstractDVO(abstractDVO);	
		
					responseDVO = eventCreationService.getSelectedRequestedApplicationDetails(requestDVO);
					
					ListDVO listDVO = (ListDVO)responseDVO.getM_abstractDVO();
					m_lAvailableRequestedApplFinalList = (ArrayList)listDVO.getList();
					
					
					//clearing off the selected application.
					setM_lRequestedApplSelectedDVOList(new ArrayList<RequestedApplicationDVO>());
					setM_lProdVolRequestedApplSelectedDVOList(new ArrayList<RequestedApplicationDVO>());
					if(null!=m_lAvailableRequestedApplFinalListFltr){
						m_lAvailableRequestedApplFinalListFltr.clear();
					}
					
					//resetDataGrid("reqAppFormId:selectedeventsAvailableApps");//resetting the grid in order to remove filters applied
					RequestContext.getCurrentInstance().update("reqAppFormId:selectedeventsAvailableApps");
					RequestContext.getCurrentInstance().execute("PF('selectedeventsAvailableApps').clearFilters()");
				} else {
					addMessage(FacesMessage.SEVERITY_WARN, "Please select a Application to add.", null, MESSAGE_ID_REQUESTED_APPLICATION);
				}
			} catch (ApplicationException e) {
				handleApplicationException(e,MESSAGE_ID_REQUESTED_APPLICATION);
			}
		
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2:
	 * This method has been updated in Phase 2 
	 * 1. In order to implement multiple selection and deletion functionalities for Application.
	 * @return
	 */
	public String deleteIndividualApp(){
		RequestDVO requestDVO = new RequestDVO();
		RequestedApplicationDVO applicationDVO = null;
		HashMapDVO hmapDVO = new HashMapDVO();
		HashMap hmap = new HashMap();
		if(null!=m_lRequestedApplToRemoveSelectedDVOList && !m_lRequestedApplToRemoveSelectedDVOList.isEmpty()){
			try {
				
				List<RequestedApplicationDVO> lRequestedApplList = new ArrayList<RequestedApplicationDVO>();
				
				for(RequestedApplicationDVO m_RequestedApplFinalDVO : m_lRequestedApplToRemoveSelectedDVOList){
					applicationDVO = new RequestedApplicationDVO();
					applicationDVO.setM_strPlant(m_RequestedApplFinalDVO.getM_strPlant());
					applicationDVO.setM_strModel(m_RequestedApplFinalDVO.getM_strModel());
					applicationDVO.setM_strMTCType(m_RequestedApplFinalDVO.getM_strMTCType());
					applicationDVO.setM_strMTCOption(m_RequestedApplFinalDVO.getM_strMTCOption());
					applicationDVO.setM_strPartColorCode(m_RequestedApplFinalDVO.getM_strPartColorCode());
					applicationDVO.setM_strEventName(m_strEventName);
					applicationDVO.setM_nRevision(m_nEventRevision);
					
					lRequestedApplList.add(applicationDVO);
				}
				
				
				ResponseDVO responseDVO = null;
				ListDVO listDVO = new ListDVO();
				listDVO.setList(lRequestedApplList);
				requestDVO.setM_userInfoDVO(getM_userInfoDVO());
				requestDVO.setM_abstractDVO(listDVO);
				responseDVO = eventCreationService.deleteSelectedApplications(requestDVO,m_bLoaded);
				hmapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
				hmap = hmapDVO.getM_hmpMap();
				if(hmap.get(ApplicationConstantsIF.APP_CONSTANTS.IS_SUCCESS).equals(false)){
					addMessage(FacesMessage.SEVERITY_ERROR, hmap.get(ApplicationConstantsIF.APP_CONSTANTS.RETURN_MESSAGE).toString()
							, null, MESSAGE_ID_REQUESTED_APPLICATION);
				} else {
					/* After delete fetch records from Database Start */
					responseDVO = null;
					requestDVO = instantiateRequestDVO();
					AbstractDVO abstractDVO = new AbstractDVO();
					abstractDVO.setObject(prepareRequestDVOForProdVol());
					requestDVO.setM_abstractDVO(abstractDVO);
					responseDVO = eventCreationService.getSelectedRequestedApplicationDetails(requestDVO);
					
					ListDVO listReqApplDVO = (ListDVO)responseDVO.getM_abstractDVO();
					if(null != listReqApplDVO)
						m_lAvailableRequestedApplFinalList = (ArrayList)listReqApplDVO.getList();
					else
						m_lAvailableRequestedApplFinalList = new ArrayList<RequestedApplicationDVO>();
						
					
					if(null!=m_lAvailableRequestedApplFinalListFltr){
						m_lAvailableRequestedApplFinalListFltr.removeAll(m_lRequestedApplToRemoveSelectedDVOList);
					}
					m_lRequestedApplToRemoveSelectedDVOList.clear();
					//resetDataGrid("reqAppFormId:selectedeventsAvailableApps");//resetting the grid in order to remove filters applied
					RequestContext.getCurrentInstance().update("reqAppFormId:selectedeventsAvailableApps");
					RequestContext.getCurrentInstance().execute("PF('selectedeventsAvailableApps').clearFilters()");
					/* After delete fetch records from Database End */
				}
				
				
				//Commented the below code block as business does not require the Available Application grid to be refreshed after remove.
				
				
				//fetching all prod volume and also removing already selected records using query. 
				//getProdVolumeApplicationList("deleteIndividualApp"); //Not required as per business only to be refreshed when prod vol button is clicked.
				
				
			} catch (ApplicationException e) {
				handleApplicationException(e,MESSAGE_ID_REQUESTED_APPLICATION);
			}
		}else{
			addMessage(FacesMessage.SEVERITY_WARN, "Please select an Application to remove.", null, MESSAGE_ID_REQUESTED_APPLICATION);
		}
		return null;
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2:
	 * This method is called on click of Remove All button on the Requested Application screen.
	 */
	public void removeAllApplicationValidation(){
		
		if(null==m_lAvailableRequestedApplFinalList || m_lAvailableRequestedApplFinalList.isEmpty()){
			addMessage(FacesMessage.SEVERITY_WARN, "No Applications to remove.", null, MESSAGE_ID_REQUESTED_APPLICATION);
			return;
		}
		
		if(null!=m_lRequestedApplToRemoveSelectedDVOList && !m_lRequestedApplToRemoveSelectedDVOList.isEmpty()){
			RequestContext.getCurrentInstance().execute("PF('confirmDialogRemoveAllSelectedReqAppl').show();");
			return;
		}
		
		RequestContext.getCurrentInstance().execute("PF('confirmDialogRemoveAllReqAppl').show();");
		
	}
	
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2:
	 * This method is called on click of Remove All button on the Requested Application screen after validations are done.
	 * 1. Deletes All selected applications.
	 * 2. Deletes all filtered applications. 
	 */
	public void removeAllApplication(){

		RequestDVO requestDVO = new RequestDVO();
		RequestedApplicationDVO applicationDVO = null;
		HashMapDVO hmapDVO = new HashMapDVO();
		HashMap hmap = new HashMap();
		ResponseDVO responseDVO = new ResponseDVO();
		if(null!=m_lAvailableRequestedApplFinalList && !m_lAvailableRequestedApplFinalList.isEmpty()){
			try {
				List<RequestedApplicationDVO> lRequestedApplList = new ArrayList<RequestedApplicationDVO>();
				if(null!=m_lAvailableRequestedApplFinalListFltr && !m_lAvailableRequestedApplFinalListFltr.isEmpty()){
					for(RequestedApplicationDVO m_RequestedApplFinalDVO : m_lAvailableRequestedApplFinalListFltr){
						applicationDVO = new RequestedApplicationDVO();
						applicationDVO.setM_strPlant(m_RequestedApplFinalDVO.getM_strPlant());
						applicationDVO.setM_strModel(m_RequestedApplFinalDVO.getM_strModel());
						applicationDVO.setM_strMTCType(m_RequestedApplFinalDVO.getM_strMTCType());
						applicationDVO.setM_strMTCOption(m_RequestedApplFinalDVO.getM_strMTCOption());
						applicationDVO.setM_strPartColorCode(m_RequestedApplFinalDVO.getM_strPartColorCode());
						applicationDVO.setM_strEventName(m_strEventName);
						applicationDVO.setM_nRevision(m_nEventRevision);
						
						lRequestedApplList.add(applicationDVO);
					}
				} else{
					for(RequestedApplicationDVO m_RequestedApplFinalDVO : m_lAvailableRequestedApplFinalList){
						applicationDVO = new RequestedApplicationDVO();
						applicationDVO.setM_strPlant(m_RequestedApplFinalDVO.getM_strPlant());
						applicationDVO.setM_strModel(m_RequestedApplFinalDVO.getM_strModel());
						applicationDVO.setM_strMTCType(m_RequestedApplFinalDVO.getM_strMTCType());
						applicationDVO.setM_strMTCOption(m_RequestedApplFinalDVO.getM_strMTCOption());
						applicationDVO.setM_strPartColorCode(m_RequestedApplFinalDVO.getM_strPartColorCode());
						applicationDVO.setM_strEventName(m_strEventName);
						applicationDVO.setM_nRevision(m_nEventRevision);
						
						lRequestedApplList.add(applicationDVO);
					}
				}
				
				ListDVO listDVO = new ListDVO();
				listDVO.setList(lRequestedApplList);
				requestDVO.setM_userInfoDVO(getM_userInfoDVO());
				requestDVO.setM_abstractDVO(listDVO);
				
				responseDVO = eventCreationService.deleteSelectedApplications(requestDVO,m_bLoaded);
				hmapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
				hmap = hmapDVO.getM_hmpMap();
				if(hmap.get(ApplicationConstantsIF.APP_CONSTANTS.IS_SUCCESS).equals(false)){
					addMessage(FacesMessage.SEVERITY_ERROR, hmap.get(ApplicationConstantsIF.APP_CONSTANTS.RETURN_MESSAGE).toString()
							, null, MESSAGE_ID_REQUESTED_APPLICATION);
				} else {
					m_lAvailableRequestedApplFinalList.removeAll(lRequestedApplList);
					if(null!=m_lAvailableRequestedApplFinalListFltr){
						m_lAvailableRequestedApplFinalListFltr.removeAll(lRequestedApplList);
					}
					RequestContext.getCurrentInstance().execute("PF('selectedeventsAvailableApps').clearFilters()");
					RequestContext.getCurrentInstance().update("reqAppFormId:selectedeventsAvailableApps");
					resetDataGrid("reqAppFormId:selectedeventsAvailableApps");//resetting the grid in order to remove filters applied
				}
				//Commented the below code block as business does not require the Available Application grid to be refreshed after remove.
				
				
				//fetching all prod volume and also removing already selected records using query. 
				//getProdVolumeApplicationList("deleteIndividualApp");//Not required as per business only to be refreshed when prod vol button is clicked.
				
				
			} catch (ApplicationException e) {
				handleApplicationException(e,MESSAGE_ID_REQUESTED_APPLICATION);
			}catch (Exception e) {
				handleSystemException(e,MESSAGE_ID_REQUESTED_APPLICATION);
			}
		}else{
			addMessage(FacesMessage.SEVERITY_WARN, "No Applications to remove.", null, MESSAGE_ID_REQUESTED_APPLICATION);
		}
	
	}
	
	public void availableAppsListener(FilterEvent filterEvent) {
		m_lAvailableRequestedApplFinalListFltr.size();
		}
	
	
	public String returnToReqApplicationTab(){
		RequestDVO requestDVO = instantiateRequestDVO();
		AbstractDVO abstractDVO = new AbstractDVO();
		abstractDVO.setObject(prepareRequestDVOForProdVol());
		requestDVO.setM_abstractDVO(abstractDVO);	
		
		try {
			getSelectedRequestedApplicationDetails();
		} catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_REQUESTED_APPLICATION);
		}catch (Exception ex) {
			handleSystemException(ex, MESSAGE_ID_REQUESTED_APPLICATION);
		}
		
		m_bApplicationDeleteFlag = false;
		m_bApplicationEditFlag = false;
		m_bRequestedApplicationLoadScreen = false;
		tabActiveIndex = 6;//TODO - Update this value back to 6 once we have New Model Tab in place. *****Updated the value to 6******
		return "createEventDetails?faces-redirect=true";
		
	}
	public String returnToReqApplicationDetails(){
		RequestDVO requestDVO = instantiateRequestDVO();
		AbstractDVO abstractDVO = new AbstractDVO();
		abstractDVO.setObject(prepareRequestDVOForProdVol());
		requestDVO.setM_abstractDVO(abstractDVO);
		
		ResponseDVO responseDVO = null;

		try {
			responseDVO = eventCreationService.getSelectedRequestedApplicationDetails(requestDVO);
		} catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		}catch (Exception ex) {
			handleSystemException(ex, MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		}
		
		ListDVO listDVO = (ListDVO)responseDVO.getM_abstractDVO();
		if(null != listDVO)
			m_lAvailableRequestedApplFinalList = (ArrayList)listDVO.getList();
		
		if(null!=m_lAvailableRequestedApplFinalList && m_lAvailableRequestedApplFinalList.size()>0){
			
		}
		return "requestedapplicationdetails?faces-redirect=true";
		
	}
	
	private void populateAppAddEditDropDown() throws ApplicationException{
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO =  new RequestDVO();
		List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
		AbstractDVO abstractDVO = new AbstractDVO();
		//Dropdown object for event stage code
		DropdownDVO obj = null;
		
		obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.PLANT_TARGET_DROPDOWN,
				  EventCreationSQLIF.TARGET_PLANT_LIST_ADD_EDIT_APPLICATION_DD,
				  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
				  ApplicationConstantsIF.APP_CONSTANTS.DISPLAY_CODE_COLUMN,null);
		
		  inList.add(obj);
		  
		  
		  
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.REQ_APP_MODEL_DROPDOWN,
		  EventCreationSQLIF.MODEL_CODE_LIST_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);
		
		  inList.add(obj);
		  
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN,
		  EventCreationSQLIF.TYPE_CODE_LIST_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);
		
		  inList.add(obj);
		  
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN,
		  EventCreationSQLIF.OPTION_LIST_DD,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,null);
		  
		  
		
		  inList.add(obj);
		abstractDVO.setObject(inList);
		requestDVO.setM_abstractDVO(abstractDVO);
			
		  
		
		
		
		responseDVO = eventCreationService.populateDropdown(requestDVO);
		
		LinkedHashMap<String,LinkedHashMap<Object,Object>> outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
		m_hmpPlantTarget = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.PLANT_TARGET_DROPDOWN);
		m_hmpReqAppModel = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.REQ_APP_MODEL_DROPDOWN);
		m_hmpType = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN);
		m_hmpOption = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN);
		m_hmpColor = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.COLOR_DROPDOWN);
	}
	
	public String addNewApplication(){
		m_bApplicationEditFlag = false;
		m_bRequestedApplicationLoadScreen = false;
		m_RequestedApplicationDVO = new RequestedApplicationDVO();
		try {
			populateAppAddEditDropDown();
		} catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		
		assignAppAddEditValues(m_bApplicationEditFlag);
		return "application?faces-redirect=true";
	}
	
	public String addNewApplicationAddEdit(){
		m_bApplicationEditFlag = false;
		m_RequestedApplicationDVO = new RequestedApplicationDVO();
		
		try {
			populateAppAddEditDropDown();
		} catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		
		assignAppAddEditValues(m_bApplicationEditFlag);
		m_bRequestedApplicationLoadScreen = true;
		return "application?faces-redirect=true";
	}
	
	public String addEditApplicationDetails(boolean bIsReqapplication) throws ApplicationException{
		// call to Service layer through Dependency Injection
		
		RequestDVO requestDVO = instantiateRequestDVO();
		RequestedApplicationDVO requestedApplicationDVO = new RequestedApplicationDVO();
		
		requestedApplicationDVO.setM_strPlant(bIsReqapplication ? m_RequestedApplicationDVO.getM_strPlantTarget() : m_strPlantTarget);
		requestedApplicationDVO.setM_strModel(bIsReqapplication ? m_RequestedApplicationDVO.getM_strReqAppModel() : m_strReqAppModel);
		requestedApplicationDVO.setM_strMTCType(bIsReqapplication ? m_RequestedApplicationDVO.getM_strType() : m_strType);
		requestedApplicationDVO.setM_strMTCOption(bIsReqapplication ? m_RequestedApplicationDVO.getM_strOption() : m_strOption);
		requestedApplicationDVO.setM_strPartColorCode(bIsReqapplication ? m_RequestedApplicationDVO.getM_strPartColorCode() : m_strColor);
		requestedApplicationDVO.setM_strEventName(m_strEventName);
		requestedApplicationDVO.setM_nRevision(m_nEventRevision);
		HashMap hashMap = new HashMap();
		HashMapDVO hashMapDVO = new HashMapDVO();

		hashMap.put(ApplicationConstantsIF.HMAP_KEY.REQ_APP_DVO_ORIGINAL, m_RequestedApplDetailsDVO);
		hashMap.put(ApplicationConstantsIF.HMAP_KEY.REQ_APP_DVO_FOR_UPDATE, requestedApplicationDVO);
		hashMap.put(ApplicationConstantsIF.HMAP_KEY.ADD_UPDATE_DELETE_FLAG, m_bApplicationEditFlag ? m_bApplicationDeleteFlag ? ApplicationConstantsIF.APP_CONSTANTS.DELETE_FLAG : ApplicationConstantsIF.APP_CONSTANTS.UPDATE_FLAG : m_bApplicationDeleteFlag ? ApplicationConstantsIF.APP_CONSTANTS.DELETE_FLAG :ApplicationConstantsIF.APP_CONSTANTS.ADD_FLAG );
		hashMap.put(ApplicationConstantsIF.HMAP_KEY.REQ_APP_DVO_ISEVENTLOADED, m_bLoaded);
		hashMapDVO.setM_hmpMap(hashMap);
		
		requestDVO.setM_abstractDVO(hashMapDVO);	
			
				eventCreationService.addEditApplicationDetails(requestDVO);
			
		return null;
	}
	public String deleteSelApplication(){
		m_bApplicationDeleteFlag = true;
		try {
			addEditApplicationDetails(true);
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		}
		return null;
	}
	

	
	public void showAddUpdateDialog(String task){
		m_addEditExchngRate = new ExchangeRateDVO();
		if(null != task && task.equalsIgnoreCase("Detail")){
			m_addEditExchngRate.setM_strExchangeRate(m_selectedExchngRate.getM_strExchangeRate());
			m_addEditExchngRate.setM_strFromCurrency(m_selectedExchngRate.getM_strFromCurrency());
			m_addEditExchngRate.setM_strToCurrency(m_selectedExchngRate.getM_strToCurrency());
			m_addEditExchngRate.setM_strEventName(m_selectedExchngRate.getM_strEventName());
			m_addEditExchngRate.setM_intEventRevNo(m_selectedExchngRate.getM_intEventRevNo());
			isAddOperation = false;
		} else {
			isAddOperation = true;
		}
	}
	
	public void saveExchngRate(boolean doCloseDialog){
		boolean isSuccess = false;
		RequestDVO requestDVO = instantiateRequestDVO();
		HashMapDVO hmapDVO = new HashMapDVO();
		HashMap hmap = new HashMap();
		m_addEditExchngRate.setM_intEventRevNo(m_nEventRevision);
		m_addEditExchngRate.setM_strEventName(m_strEventName);
		hmap.put(ApplicationConstantsIF.HMAP_KEY.EXCHANGE_RATE_DETAILS, m_addEditExchngRate);
		hmap.put(ApplicationConstantsIF.HMAP_KEY.TASK, isAddOperation ? "ADD" : "UPDATE");
		hmapDVO.setM_hmpMap(hmap);
		try{
			requestDVO.setM_abstractDVO(hmapDVO);
			if(validateExchngeRateValues()){
				isSuccess = eventCreationService.saveExchangeRate(requestDVO);
				if(isSuccess){
					if(isAddOperation)
						addMessage(FacesMessage.SEVERITY_INFO, "Record added succesfully", null, null);
					else
						addMessage(FacesMessage.SEVERITY_INFO, "Record updated successfully", null, null);
					
					m_selectedExchngRate.setM_strExchangeRate(m_addEditExchngRate.getM_strExchangeRate());
					m_selectedExchngRate.setM_strFromCurrency(m_addEditExchngRate.getM_strFromCurrency());
					m_selectedExchngRate.setM_strToCurrency(m_addEditExchngRate.getM_strToCurrency());
					EventDVO eventDVO = new EventDVO();
					eventDVO.setM_strEventName(m_strEventName);
					eventDVO.setM_nEventRevision(m_nEventRevision);
					eventDVO.setM_strEventDesc(m_strEventDesc);
					eventDVO.setM_strEventType(m_strEventType);
					requestDVO.setM_abstractDVO(eventDVO);
					populateExchangeRates(requestDVO);
				} else {
					if(isAddOperation)
						addMessage(FacesMessage.SEVERITY_INFO, "Unable to add the record", null, null);
					else
						addMessage(FacesMessage.SEVERITY_INFO, "Unable to update the record", null, null);
				}
				if(doCloseDialog){
					RequestContext context = RequestContext.getCurrentInstance();
					context.execute("PF('addEditExchngRateDlg').hide();");
				} else{
					if(isAddOperation){
						isAddOperation = false;
					}
				}
			}
		} catch(ApplicationException e){
			handleApplicationException(e);
		}
	}
	
	private boolean validateExchngeRateValues(){
		if(isAddOperation){
			if(Utility.isStringNullOrEmpty(m_addEditExchngRate.getM_strFromCurrency())){
				addMessage(FacesMessage.SEVERITY_WARN, "From Currency Code must be entered", null, MESSAGE_ID_DIALOG_FORM);
				return false;
			} 
			if( Utility.isStringNullOrEmpty(m_addEditExchngRate.getM_strToCurrency())){
				addMessage(FacesMessage.SEVERITY_WARN, "To Currency Code must be entered", null, MESSAGE_ID_DIALOG_FORM);
				return false;
			} 
		}
		if( Utility.isStringNullOrEmpty(m_addEditExchngRate.getM_strExchangeRate())){
			addMessage(FacesMessage.SEVERITY_WARN, "Exchange Rate must be entered", null, MESSAGE_ID_DIALOG_FORM);
			return false;
		}
		return true;
	}
	public void loadCostChangeReasonDlg(String actionParam){
		m_bCostChangeAddFlag = false;
		m_strActionCostChangeReason  = actionParam;
		try{
		if(m_strActionCostChangeReason.equalsIgnoreCase("Details") || m_strActionCostChangeReason.equalsIgnoreCase("AddNew")){
			m_bCostChangeAddFlag = m_strActionCostChangeReason.equalsIgnoreCase("AddNew") ? true : false;
			if(!m_bCostChangeAddFlag  && m_CostChangeReasonSelectedDVO==null){
				addMessage(FacesMessage.SEVERITY_INFO, "Please select a record", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
				}else{
					popuplateCostChangeReasonDropdown();
					m_strCostCategory = m_bCostChangeAddFlag ? ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE : m_CostChangeReasonSelectedDVO.getM_strCostChangeCode();
					m_strPriority = m_bCostChangeAddFlag ? ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING : m_CostChangeReasonSelectedDVO.getM_strPriority();
					m_strCostChangeCode = m_bCostChangeAddFlag ? ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE : m_CostChangeReasonSelectedDVO.getM_strCostCategoryCode();
					
					RequestContext.getCurrentInstance().update(":addEditCostChangeReasonDlg");
					RequestContext.getCurrentInstance().execute("PF('addEditCostChangeReasonDlg').show();");
				}
			
		}else if(m_strActionCostChangeReason.equalsIgnoreCase("Delete")) {
			if(null == m_CostChangeReasonSelectedDVO || null == m_lCostChangeReasonlList || m_lCostChangeReasonlList.size()==0){
				addMessage(FacesMessage.SEVERITY_INFO, "Please select a record", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			}else{
				m_strCostCategory = m_CostChangeReasonSelectedDVO.getM_strCostChangeCode();
				m_strPriority = m_CostChangeReasonSelectedDVO.getM_strPriority();
				m_strCostChangeCode = m_CostChangeReasonSelectedDVO.getM_strCostCategoryCode();
				m_strCostChangeReasonFlag = ApplicationConstantsIF.APP_CONSTANTS.DELETE_FLAG;
				m_strConfirmationMsgCCR = "Are you sure you want to delete the record ?";
				RequestContext.getCurrentInstance().update("confirmDialogCCR");
				RequestContext.getCurrentInstance().execute("PF('confirmDialogCCR').show();");
			}
		}
		}catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_EVENT);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT);
		}
		
	}
	
	
	public void deleteCostChangesAction(String strCostCategChangeCode){
		RequestDVO requestDVO = new RequestDVO();
		HashMapDVO hmapDVO = new HashMapDVO();
		HashMap hmap = new HashMap();
		CostChangeReasonDVO costChangeReasonDVO = new CostChangeReasonDVO();
		
		if(null != m_CostBegEffDateSelectedDVO){
		costChangeReasonDVO.setM_strEventName(m_strEventName);
		costChangeReasonDVO.setM_nEventRevision(m_nEventRevision);
		costChangeReasonDVO.setM_dateCostBegEffDate(m_CostBegEffDateSelectedDVO.getM_dateCostBegEffDate());
		hmap.put(ApplicationConstantsIF.HMAP_KEY.COST_CHANGE_DVO, costChangeReasonDVO);
		hmap.put(ApplicationConstantsIF.HMAP_KEY.COST_CATEG_CHANGE_CODE, strCostCategChangeCode);
		hmapDVO.setM_hmpMap(hmap);
		try{
			requestDVO.setM_abstractDVO(hmapDVO);
			eventCreationService.deleteCostChanges(requestDVO);
		} catch (ApplicationException applicationException) {
			handleApplicationException(applicationException);
		}
		}
	}
	
	
	public boolean isM_bCostChangeAddFlag() {
		return m_bCostChangeAddFlag;
	}

	public void setM_bCostChangeAddFlag(boolean costChangeAddFlag) {
		m_bCostChangeAddFlag = costChangeAddFlag;
	}

	private void popuplateCostChangeReasonDropdown() throws ApplicationException{
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO =  new RequestDVO();
		List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
		AbstractDVO abstractDVO = new AbstractDVO();
		//Dropdown object for event stage code
		DropdownDVO obj = null;
		obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.COST_CATEGORY_DD,
				  EventCreationSQLIF.GET_COST_CATEGORY,
				  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
				  ApplicationConstantsIF.APP_CONSTANTS.CODE_DESC_TEXT_COLUMN,null);

		  inList.add(obj);
	      obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.GET_COST_CHANGE_CODE_DD,
		  EventCreationSQLIF.GET_COST_CHANGE_CODE,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
		  ApplicationConstantsIF.APP_CONSTANTS.CODE_DESC_TEXT_COLUMN,null);

		  inList.add(obj);

		abstractDVO.setObject(inList);
		requestDVO.setM_abstractDVO(abstractDVO);
		responseDVO = eventCreationService.populateDropdown(requestDVO);
		LinkedHashMap<String,LinkedHashMap<Object,Object>> outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
		m_hmpCostCategory = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.COST_CATEGORY_DD);
		m_hmpCostChangeCode = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.GET_COST_CHANGE_CODE_DD);
	}
	public void displayConfirmDialog(String actionParam){
		action = actionParam;
		boolean bDisplayConfirmationDialog = true;
		
		if(action.equalsIgnoreCase("OK") || action.equalsIgnoreCase("Apply")){
			if(isAddOperation){
				m_strConfirmationMsg = "Are you sure you want to add this record ?";
				if(bDisplayConfirmationDialog){
					RequestContext.getCurrentInstance().execute("PF('confirmDialogIsAddOperationOkApply').show();");
				}
			} else{
				m_strConfirmationMsg = "Are you sure you want to update this record ?";
				if(bDisplayConfirmationDialog){
					RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApply').show();");
				}
			}
			
		} else if(action.equalsIgnoreCase("Cancel")) {
			bDisplayConfirmationDialog = false;
			try {
				// Refresh FEM list from database before navigating back to ensure 
				// the table reflects any changes made via Apply
				EventDVO eventDVO = new EventDVO();
				eventDVO.setM_strEventName(m_strEventName);
				eventDVO.setM_nEventRevision(m_nEventRevision);
				eventDVO.setM_strEventDesc(m_strEventDesc);
				eventDVO.setM_strEventType(m_strEventType);
				RequestDVO requestDVO = instantiateRequestDVO();
				requestDVO.setM_abstractDVO(eventDVO);
				populateFrameEngineMissionLinks(requestDVO);
			} catch (ApplicationException e) {
				handleApplicationException(e, MESSAGE_ID_FEM_LINKS);
			} catch (Exception e) {
				handleSystemException(e, null);
			}
			try {
				FacesContext.getCurrentInstance().getExternalContext().redirect("createEventDetails.xhtml");
			} catch (IOException e) {
				handleSystemException(e, null);
			}
		}else if(action.equalsIgnoreCase("Delete")){
			if(!isAddOperation){
				RequestContext.getCurrentInstance().execute("PF('confirmDialogNotAddOperationDelete').show();");
			}else{
				addMessage(FacesMessage.SEVERITY_WARN, "You cannot delete a new record", null, MESSAGE_ID_FEM_LINKS);
			}
		}else if(action.equalsIgnoreCase("DeleteFromDetails")){
			m_strConfirmationMsg = "Are you sure you want to delete the record";
			RequestContext.getCurrentInstance().execute("PF('confirmDialogFEM').show();");
		}
	}
	public void displayConfirmDialogEvent(String actionParam){
		m_strActionEvent = actionParam;
		boolean bShowConfirmationDlg = false;
		boolean bAvailableFlag = false;
		try{
		if(m_strActionEvent.equalsIgnoreCase("OK") || m_strActionEvent.equalsIgnoreCase("Apply")){
			
			if(validateAddEditEvent()){
				
				//End date changes
				if(m_strEventType.equals("MPCE") && !m_bFreezed && !Utility.isStringNullOrEmpty(m_strEndDate) && !Utility.isStringNullOrEmpty(m_strEndDateOriginal)
					&& StringUtils.equals(m_strEndDate, m_strEndDateOriginal)
					){
					if(m_bIsCreateEvent){
						RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyEndDateChanged').show();");
						return;
					}else{
						RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyUpdateEndDateChanged').show();");
						return;
					}
				}
				
				//Validation for duplicate MTOs.
				if(!m_bolIsIPSUser){
					if(validateDuplicateMTOs("displayConfirmDialogEvent")){
						return;
					}
				}
				
				
				if(m_bIsCreateEvent){
					m_strConfirmationMsg = "Are you sure you want to add this record ?";
					RequestContext.getCurrentInstance().execute("PF('confirmDialogAddEventOkApplyIsCreateEvent').show();");
				}else{
					m_strConfirmationMsg = "Are you sure you want to update this record ?";
					RequestContext.getCurrentInstance().execute("PF('confirmDialogAddEventOkApply').show();");
				}
				bShowConfirmationDlg = true;
			}else{
				bShowConfirmationDlg = false;
			}
		} else if(m_strActionEvent.equalsIgnoreCase("Cancel")) {
				m_strConfirmationMsg = "Are you sure you want to cancel ?";
				RequestContext.getCurrentInstance().execute("PF('confirmDialogAddEventCancel').show();");
				bShowConfirmationDlg = true;
		} else if(m_strActionEvent.equalsIgnoreCase("Delete")) {
			bAvailableFlag = checkIfEventAvailable();
			if(bAvailableFlag){
				bShowConfirmationDlg = true;
				m_strConfirmationMsg = "Are you sure you want to delete the record ?";
				RequestContext.getCurrentInstance().execute("PF('confirmDialogAddEventDelete').show();");
			}else{
				bShowConfirmationDlg = false;
				addMessage(FacesMessage.SEVERITY_WARN, "You cannot delete a new record", null, null);  		//change according defect 820 phase2 sprint1 
			}
		}
		
		
		}catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_EVENT);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT);
		}
	}
	
	/**
	 * This method is used to Validate duplicate MTOs.
	 * @return
	 */
	public boolean validateDuplicateMTOs(String calledFrom){
		//Validation for duplicate MTOs.
		if(m_strEventType.equals("MPCE") && !m_bFreezed ){
			//Logic to check duplicate MTOs based on Target Model Dev Code(first 3 characters matching and last character should be different).
			//warning: In case logic changed here need to apply same logic in validateOkApplyRequestedApplication()
			if(null!=m_lRequestedApplList && !m_lRequestedApplList.isEmpty()){
				boolean b_duplicateMTOs=false;
				for(RequestedApplicationDVO duplicateCheck : m_lRequestedApplList){
					if(b_duplicateMTOs)
						break;
					
					for(RequestedApplicationDVO checkIn : m_lRequestedApplList){
						if(!(duplicateCheck.equals(checkIn)) && duplicateCheck.getM_strModel()!=null && checkIn.getM_strModel()!=null &&
								StringUtils.equals(duplicateCheck.getM_strModel().substring(0, 3),checkIn.getM_strModel().substring(0, 3)) &&
								!StringUtils.equals(duplicateCheck.getM_strModel().substring(3, 4),checkIn.getM_strModel().substring(3, 4)) 
								
								){
							
							b_duplicateMTOs = true;
							break;//as in case there more than 2 such record the list would have duplicate by adding toRemove again.
						}
					}
				}
				
				if(b_duplicateMTOs){
					if(m_bIsCreateEvent){
						RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyDuplicateMTOs').show();");
						return true;
					}else{
						RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyUpdateDuplicateMTOs').show();");
						return true;
					}
				} else if(("END_DATE_DIALOG").equals(calledFrom)){
					if(m_bIsCreateEvent){
						m_strConfirmationMsg = "Are you sure you want to add this record ?";
						RequestContext.getCurrentInstance().execute("PF('confirmDialogAddEventOkApplyIsCreateEvent').show();");
					}else{
						m_strConfirmationMsg = "Are you sure you want to update this record ?";
						RequestContext.getCurrentInstance().execute("PF('confirmDialogAddEventOkApply').show();");
					}
				}
			} else if(("END_DATE_DIALOG").equals(calledFrom)){
				if(m_bIsCreateEvent){
					m_strConfirmationMsg = "Are you sure you want to add this record ?";
					RequestContext.getCurrentInstance().execute("PF('confirmDialogAddEventOkApplyIsCreateEvent').show();");
				}else{
					m_strConfirmationMsg = "Are you sure you want to update this record ?";
					RequestContext.getCurrentInstance().execute("PF('confirmDialogAddEventOkApply').show();");
				}
			}
		}
		return false;
	}
	
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method is specific for E2 To Actual Event details screen
	 * called on click of Ok, Apply and Cancel buttons on createE2aEventDetails screen
	 * @param actionParam
	 */
	public void displayConfirmDialogE2aEvent(String actionParam){
		
		m_strActionEvent = actionParam;
		try{
			if(m_strActionEvent.equalsIgnoreCase("OK") || m_strActionEvent.equalsIgnoreCase("Apply")){
				
				if(validateAddEditE2aEvent()){
					if(m_bIsCreateEvent){
						RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyIsCreateEvent').show();");
					}else{
						RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyModifyEvent').show();");
					}
				}
			} else if(m_strActionEvent.equalsIgnoreCase("Cancel")) {
				RequestContext.getCurrentInstance().execute("PF('confirmDialogCreateEventCancel').show();");
			} 
		}
		catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_E2A_EVENT_DETAILS);
		}
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method is called to save/cancel E2A event creation
	 * @return
	 */
	public String performE2aEventAction(){
		
		try{
			if(m_strActionEvent.equalsIgnoreCase("Apply")){
				addUpdateE2aEvent(false);
			}
			else if(m_strActionEvent.equalsIgnoreCase("Ok")){
				addUpdateE2aEvent(false);
				if(m_bIsCreateEvent){
					return "index?faces-redirect=true";
				}
				else{
					FacesContext facesContext = FacesContext.getCurrentInstance();
					SearchEventBackingBean searchEventBackingBean = (SearchEventBackingBean) facesContext.getApplication()
					    .getVariableResolver().resolveVariable(facesContext, "searchEventBackingBean");
						
					EventDVO eventDVO = eventSearchDVO;
						
					if(m_bIsCreateModify){
						m_bIsCreateModify=false;
						return "index?faces-redirect=true";
					}
					else {
						m_strE2aYear = "";
						m_strE2aCustomID = "";
						m_strE2aEventName = "";
						m_strE2aEventType = "";
						m_strE2aEventDesc = "";
						m_bDescriptionEditable = false;
						m_bFreezed = false;
						return searchEventBackingBean.returnToSearchScreen(eventDVO);
					}
				}
			}
			else if(m_strActionEvent.equalsIgnoreCase("Cancel")) {
				if(m_bIsCreateEvent){
					return "index?faces-redirect=true";
				}else{
					FacesContext facesContext = FacesContext.getCurrentInstance();
					SearchEventBackingBean searchEventBackingBean = (SearchEventBackingBean) facesContext.getApplication()
					    .getVariableResolver().resolveVariable(facesContext, "searchEventBackingBean");
					
					EventDVO eventDVO = eventSearchDVO;
					if(m_bIsCreateModify){
						m_bIsCreateModify=false;
						return "index?faces-redirect=true";
					}
					else {
						m_strE2aYear = "";
						m_strE2aCustomID = "";
						m_strE2aEventName = "";
						m_strE2aEventType = "";
						m_strE2aEventDesc = "";
						m_bDescriptionEditable = false;
						m_bFreezed = false;
						return searchEventBackingBean.returnToSearchScreen(eventDVO);
					}
				}
				
			}
		}
		catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_E2A_EVENT_DETAILS);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_E2A_EVENT_DETAILS);
		}
		return null;
	}
	
	private boolean checkIfEventAvailable() throws ApplicationException{
		boolean bAvailableFlag = false;
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO = new RequestDVO();
		EventDVO eventDVO =  new EventDVO();
		eventDVO.setM_strEventName(m_strEventName);
		eventDVO.setM_nEventRevision(m_nEventRevision);
		requestDVO.setM_abstractDVO(eventDVO);
		bAvailableFlag = eventCreationService.checkIfEventAvailable(requestDVO);
		return bAvailableFlag;
	}
	private boolean checkIfCostChangeReasonAvailable() throws ApplicationException{
		boolean bAvailableFlag = false;
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO = new RequestDVO();
		CostChangeReasonDVO costChangeReasonDVO = new CostChangeReasonDVO();
		
		costChangeReasonDVO.setM_strEventName(m_strEventName);
		costChangeReasonDVO.setM_nEventRevision(m_nEventRevision);
		costChangeReasonDVO.setM_strCostCategory(m_strCostCategory);
		costChangeReasonDVO.setM_strPriority(m_strPriority);
		requestDVO.setM_abstractDVO(costChangeReasonDVO);
		
			bAvailableFlag = eventCreationService.checkIfCostChangeReasonAvailable(requestDVO);
		
		return bAvailableFlag;
	}
	public void displayConfirmDialogCCR(String actionParam){
		m_strActionCostChangeReason = actionParam;
		
			boolean isDisplayConfirmationDialog = true;
			if(m_strActionCostChangeReason.equalsIgnoreCase("OK") || m_strActionCostChangeReason.equalsIgnoreCase("Apply")){
				if(validateCostChangeReason()){
					m_strCostChangeReasonFlag = m_bCostChangeAddFlag ? ApplicationConstantsIF.APP_CONSTANTS.ADD_FLAG :ApplicationConstantsIF.APP_CONSTANTS.UPDATE_FLAG; 
					m_strConfirmationMsgCCR = "Are you sure you want to add this record ?";
					RequestContext.getCurrentInstance().execute("PF('confirmDialogCCROkApply').show();");
				}else{
					isDisplayConfirmationDialog = false;
				}
			} else if(m_strActionCostChangeReason.equalsIgnoreCase("Cancel")) {
				m_strConfirmationMsgCCR = "Are you sure you want to cancel ?";
				RequestContext.getCurrentInstance().execute("PF('confirmDialogCCRCancel').show();");
			} else if(m_strActionCostChangeReason.equalsIgnoreCase("Delete")) {
				try {
					isDisplayConfirmationDialog = checkIfCostChangeReasonAvailable();
				}catch (ApplicationException e) {
					handleApplicationException(e, MESSAGE_ID_COST_CHANGE_REASON_FORM);
				} catch(Exception ex){
					handleSystemException(ex,MESSAGE_ID_COST_CHANGE_REASON_FORM);
				}
				if(isDisplayConfirmationDialog){
					m_strCostChangeReasonFlag = ApplicationConstantsIF.APP_CONSTANTS.DELETE_FLAG;
					m_strConfirmationMsgCCR = "Are you sure you want to delete the record ?";
					RequestContext.getCurrentInstance().execute("PF('confirmDialogCCR').show();");
				}else{
					clearCostChangeReasonVariables();
					addMessage(FacesMessage.SEVERITY_ERROR, "You cannot delete a new record", null, MESSAGE_ID_COST_CHANGE_REASON_FORM);
				}
				
			}
			
			isDisplayConfirmationDialog = true;
		
	}
	private boolean validateCostChangeReason(){
		
		if(Utility.isStringNullOrEmpty(m_strCostCategory)){
			addMessage(FacesMessage.SEVERITY_WARN, "Cost Category must be entered", null, MESSAGE_ID_COST_CHANGE_REASON_FORM);
			return false;
		}
		if(Utility.isStringNullOrEmpty(m_strPriority)){
			addMessage(FacesMessage.SEVERITY_WARN, "Display Priority must be entered", null, MESSAGE_ID_COST_CHANGE_REASON_FORM);
			return false;
		}else{
			if(!(Integer.parseInt(m_strPriority)>=1 && Integer.parseInt(m_strPriority)<=10)){
				addMessage(FacesMessage.SEVERITY_WARN, "Display Priority must be in the range of 1 to 10", null, MESSAGE_ID_COST_CHANGE_REASON_FORM);
				return false;
			}
		}
		if(Utility.isStringNullOrEmpty(m_strCostChangeCode)){
			addMessage(FacesMessage.SEVERITY_WARN, "Cost Change Code must be entered", null, MESSAGE_ID_COST_CHANGE_REASON_FORM);
			return false;
		}
		
		return true;
	}
	
	public void selectCostCategory(String actionParam){
		m_strActionCostCategCode = actionParam;
		if(m_strActionCostCategCode.equalsIgnoreCase("OK")){
			m_bCostCategSelectionFlag = true;
		} else if(m_strActionCostCategCode.equalsIgnoreCase("Cancel")) {
			m_bCostCategSelectionFlag = false;
		} 
		RequestContext.getCurrentInstance().update("selectCostCategCodeDlg");
		RequestContext.getCurrentInstance().execute("PF('selectCostCategCodeDlg').hide();");
		
		
	}
	
	public String performCostChangeReasonActivity(){
		try{
		if(m_strActionCostChangeReason.equalsIgnoreCase("Apply")){
			modifyCostChangeReason();
			m_bCostChangeAddFlag = false;
			return null;
		}else if(m_strActionCostChangeReason.equalsIgnoreCase("OK")){
			modifyCostChangeReason();
			m_bCostChangeAddFlag = false;
			getCostChangeReasonList();
			RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView:costChangeReasonDT");
			RequestContext.getCurrentInstance().execute("PF('confirmDialogCCR').hide();");
			RequestContext.getCurrentInstance().execute("PF('addEditCostChangeReasonDlg').hide();");
			RequestContext.getCurrentInstance().update("confirmDialogCCR");
			clearCostChangeReasonVariables();
		}else if(m_strActionCostChangeReason.equalsIgnoreCase("Cancel")) {
			getCostChangeReasonList();
			RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView:costChangeReasonDT");
			RequestContext.getCurrentInstance().update("confirmDialogCCR");
			RequestContext.getCurrentInstance().execute("PF('confirmDialogCCR').hide();");
			RequestContext.getCurrentInstance().execute("PF('addEditCostChangeReasonDlg').hide();");
			clearCostChangeReasonVariables();
			
		}else if(m_strActionCostChangeReason.equalsIgnoreCase("Delete")) {
			modifyCostChangeReason();
			getCostChangeReasonList();
			RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView:costChangeReasonDT");
			RequestContext.getCurrentInstance().execute("PF('confirmDialogCCR').hide();");
			RequestContext.getCurrentInstance().execute("PF('addEditCostChangeReasonDlg').hide();");
			RequestContext.getCurrentInstance().update("confirmDialogCCR");
			clearCostChangeReasonVariables();
		}
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_COST_CHANGE_REASON_FORM);
		}catch (Exception ex) {
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return null;
	}
	
	private void clearCostChangeReasonVariables(){
		m_strCostCategory = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
		m_strPriority = null;
		m_strCostChangeCode = ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE;
	}
	
	public String performRequestedApplicationActivity(){
		try{
		if(m_strActionApplication.equalsIgnoreCase("Apply")){
			addEditApplicationDetails(true);
			return null;
		}else if(m_strActionApplication.equalsIgnoreCase("OK")){
			addEditApplicationDetails(true);
			return redirectFromAddEditReqApp();
			
		}else if(m_strActionApplication.equalsIgnoreCase("Cancel")) {
			return redirectFromAddEditReqApp();
		}else if(m_strActionApplication.equalsIgnoreCase("Delete")) {
			deleteSelApplication();
			return redirectFromAddEditReqApp();
		}
	}catch (ApplicationException e) {
				handleApplicationException(e,MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
			} catch(Exception ex){
				handleSystemException(ex,MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
			}
		
		return null;
	}
	
	public String redirectFromAddEditReqApp(){
		if(m_bRequestedApplicationLoadScreen){
			return returnToReqApplicationDetails();
		}else{
			return returnToReqApplicationTab();
		}
	}
	
	private void modifyCostChangeReason() throws ApplicationException{
		RequestDVO requestDVO = instantiateRequestDVO();
		HashMapDVO hmapDVO = new HashMapDVO();
		HashMap hmap = new HashMap();
		CostChangeReasonDVO costChangeReasonDVO = new CostChangeReasonDVO();
		
		costChangeReasonDVO.setM_strEventName(m_strEventName);
		costChangeReasonDVO.setM_nEventRevision(m_nEventRevision);
		costChangeReasonDVO.setM_strCostCategory(m_strCostCategory);
		costChangeReasonDVO.setM_strPriority(m_strPriority);
		costChangeReasonDVO.setM_strCostChangeCode(m_strCostChangeCode);
		hmap.put(ApplicationConstantsIF.HMAP_KEY.COST_CHANGE_DVO, costChangeReasonDVO);
		hmap.put(ApplicationConstantsIF.HMAP_KEY.COST_CHANGE_FLAG, m_strCostChangeReasonFlag);
		hmapDVO.setM_hmpMap(hmap);
		requestDVO.setM_abstractDVO(hmapDVO);
		eventCreationService.modifyCostChangeReason(requestDVO);
		
	}
	
	public void processEventCreation(){
		if(validateEventCreation()){
			m_nHighestRevision = 0;
			ResponseDVO responseDVO =  new ResponseDVO();
			RequestDVO requestDVO = new RequestDVO();
			EventDVO eventDVO = new EventDVO();
			eventDVO.setM_strEventName(m_strEventNameCreate.toUpperCase());
			clearCreateEventDetailsVariables();
			m_bIsCreateEvent = true;
			m_bLoaded = false;
			m_strEventDesc = null;
			m_strPartSource = "TS";
			m_bResetSearchFieldParams = false;
			requestDVO.setM_abstractDVO(eventDVO);	
			try {
				//if(!m_strCreateEventType.equals("BIM")){
					responseDVO = eventCreationService.getHighestRevision(requestDVO);
					hashMapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
					hMap = hashMapDVO.getM_hmpMap();
					BigDecimal bdHighestRevision = (BigDecimal)hMap.get(ApplicationConstantsIF.HMAP_KEY.MAX_REVISION);
					if(null!=bdHighestRevision){
						m_nHighestRevision = Integer.parseInt(String.valueOf(bdHighestRevision));
						m_strConfirmationMsg = "This Event already exists with a revision level of " + m_nHighestRevision + ". Do you want to create a new revision of this event?";

						/**
						 * Project Id: PR03601 CART 2 Phase 2.
						 * Changes done for E2 To Actual event creation
						 * Added separate confirm dialog for E2 To Actual events 
						 */
						if("E2CE".equals(m_strCreateEventType)){
							RequestContext.getCurrentInstance().update("confirmDialogE2aEventCreate");
							RequestContext.getCurrentInstance().execute("PF('confirmDialogE2aEventCreate').show();");
						} else {
							RequestContext.getCurrentInstance().update("confirmDialogEventCreate");
							RequestContext.getCurrentInstance().execute("PF('confirmDialogEventCreate').show();");
						}
					}else{
						m_nHighestRevision =-1;

						/**
						 * Project Id: PR03601 CART 2 Phase 2.
						 * Changes done for E2 To Actual event creation
						 * Added separate confirm dialog for E2 To Actual events
						 */
						if("E2CE".equals(m_strCreateEventType)){
							RequestContext.getCurrentInstance().execute("document.getElementById('createEventFormId:confirmCreateE2a').click();");
						}else{
							RequestContext.getCurrentInstance().execute("document.getElementById('createEventFormId:confirm').click();");
						}
					}
				//}
			} catch (ApplicationException e) {
				handleApplicationException(e);
			}
		}
	}
	
	public void executeRateAction(){
		if(action.equalsIgnoreCase("OK")){
			saveExchngRate(true);
			RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView:exchngeRateDataTbl");
			RequestContext.getCurrentInstance().execute("PF('addEditExchngRateDlg').hide();");
		}
		else if(action.equalsIgnoreCase("Apply")){
			saveExchngRate(false);
		}
		else if(action.equalsIgnoreCase("Cancel")){
			RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView:exchngeRateDataTbl");
			RequestContext.getCurrentInstance().execute("PF('addEditExchngRateDlg').hide();");
		}
	}
	
	public String executeFEMAction(){
		if(action.equalsIgnoreCase("OK"))
			return saveFEMLink(true);
		else if(action.equalsIgnoreCase("Apply"))
			return saveFEMLink(false);
		else if(action.equalsIgnoreCase("Delete") || action.equalsIgnoreCase("DeleteFromDetails"))
			return deleteSelectedFEM();
		else if(action.equalsIgnoreCase("Cancel"))
			return "createEventDetails?faces-redirect=true";
		return null;
	}
	
	public String showAddUpdateFEMLink(String task){
		List<String> dropDowns = new ArrayList<String>();
		m_addUpdateFEMDVO = new FrameEngineMissionDVO();
		try{
			populateFEMDropdowns();
			if(null != task && task.equalsIgnoreCase("Detail")){
				isAddOperation = false;
				
				m_addUpdateFEMDVO.setM_strEventName(m_selectedFEMLink.getM_strEventName());
				m_addUpdateFEMDVO.setM_intRevisionNo(m_selectedFEMLink.getM_intRevisionNo());
				
				m_addUpdateFEMDVO.getM_FrameMTO().setM_strPlant(m_selectedFEMLink.getM_FrameMTO().getM_strPlant());
				m_addUpdateFEMDVO.getM_FrameMTO().setM_strModel(m_selectedFEMLink.getM_FrameMTO().getM_strModel());
				m_addUpdateFEMDVO.getM_FrameMTO().setM_strType(m_selectedFEMLink.getM_FrameMTO().getM_strType());
				m_addUpdateFEMDVO.getM_FrameMTO().setM_strOption(m_selectedFEMLink.getM_FrameMTO().getM_strOption());
				m_strSelectedFrameMTO = Utility.trimStringValue(m_addUpdateFEMDVO.getM_FrameMTO().getM_strDisplayName());
				// If current Frame value is not in the dropdown list, add it so it displays in the dropdown
				if(!Utility.isStringNullOrEmpty(m_strSelectedFrameMTO) && !m_hmapFrameMTO.containsKey(m_strSelectedFrameMTO)){
					m_hmapFrameMTO.put(m_strSelectedFrameMTO, m_strSelectedFrameMTO);
				}
				m_addUpdateFEMDVO.getM_EngineMTO().setM_strPlant(m_selectedFEMLink.getM_EngineMTO().getM_strPlant());
				m_addUpdateFEMDVO.getM_EngineMTO().setM_strModel(m_selectedFEMLink.getM_EngineMTO().getM_strModel());
				m_addUpdateFEMDVO.getM_EngineMTO().setM_strType(m_selectedFEMLink.getM_EngineMTO().getM_strType());
				m_addUpdateFEMDVO.getM_EngineMTO().setM_strOption(m_selectedFEMLink.getM_EngineMTO().getM_strOption());
				m_strSelectedEngineMTO = Utility.trimStringValue(m_addUpdateFEMDVO.getM_EngineMTO().getM_strDisplayName());
				// If current Engine value is not in the dropdown list, add it so it displays in the dropdown
				if(!Utility.isStringNullOrEmpty(m_strSelectedEngineMTO) && !m_hmapEngineMTO.containsKey(m_strSelectedEngineMTO)){
					m_hmapEngineMTO.put(m_strSelectedEngineMTO, m_strSelectedEngineMTO);
				}
				m_addUpdateFEMDVO.getM_MissionMTO().setM_strPlant(m_selectedFEMLink.getM_MissionMTO().getM_strPlant());
				m_addUpdateFEMDVO.getM_MissionMTO().setM_strModel(m_selectedFEMLink.getM_MissionMTO().getM_strModel());
				m_addUpdateFEMDVO.getM_MissionMTO().setM_strType(m_selectedFEMLink.getM_MissionMTO().getM_strType());
				m_addUpdateFEMDVO.getM_MissionMTO().setM_strOption(m_selectedFEMLink.getM_MissionMTO().getM_strOption());
				m_strSelectedMissionMTO = Utility.trimStringValue(m_addUpdateFEMDVO.getM_MissionMTO().getM_strDisplayName());
				// If current Mission value is not in the dropdown list, add it so it displays in the dropdown
				if(!Utility.isStringNullOrEmpty(m_strSelectedMissionMTO) && !m_hmapMissionMTO.containsKey(m_strSelectedMissionMTO)){
					m_hmapMissionMTO.put(m_strSelectedMissionMTO, m_strSelectedMissionMTO);
				}
			} else {
				isAddOperation = true;
				m_strSelectedFrameMTO = ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
				m_strSelectedEngineMTO = ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
				m_strSelectedMissionMTO = ApplicationConstantsIF.APP_CONSTANTS.BLANK_STRING;
				m_addUpdateFEMDVO.setM_strEventName(m_selectedFEMLink.getM_strEventName()); //TODO: Set this from the event name displayed on screen
				m_addUpdateFEMDVO.setM_intRevisionNo(m_selectedFEMLink.getM_intRevisionNo());
		}
		
		}catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_EVENT_DETAILS);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return "addEditFEMLink?faces-redirect=true";
	}
	
	public void searchMTODetails() {
		RequestDVO requestDVO = instantiateRequestDVO();
		ResponseDVO responseDVO = null;
		String vmc = m_mtoSearchDVO.getM_strVehicle();
		String plant = m_mtoSearchDVO.getM_strPlant();
		String category = m_mtoSearchDVO.getM_strCategory();
		String market = m_mtoSearchDVO.getM_strTargetMarket();
		setSelectedMTOFilterKeys();
		requestDVO.setM_abstractDVO(m_mtoSearchDVO);
		try {
			responseDVO = eventCreationService.searchMTODetails(requestDVO);
		} catch (ApplicationException e) {
			handleApplicationException(e);
		}
		resetSelectedMTOFilterValues(vmc , plant , category , market);
		if(responseDVO != null){
			ListDVO listDVO = (ListDVO) responseDVO.getM_abstractDVO();
			m_arlMTODetail = listDVO.getList();
		}
	}
	
	private void populateMTOLookupDropdowns(List<String> dropDowns) throws ApplicationException {
		RequestDVO requestDVO = new RequestDVO();
		ResponseDVO responseDVO = null;
		AbstractDVO abstractDVO = new AbstractDVO();
		LinkedHashMap<Object , Object> allDetailMap = new LinkedHashMap<Object, Object>();
		StringBuffer sqlWhereClause = new StringBuffer();
		StringBuffer sqlWhereClause2 = new StringBuffer();
		
			List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
			if(null != dropDowns){
				DropdownDVO obj = null;
				if(null == m_mtoSearchDVO.getM_strModelYear() || m_mtoSearchDVO.getM_strModelYear().isEmpty()){
					m_mtoSearchDVO.setM_strModelYear("0");
	        	}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.MODEL_YEAR_DROPDOWN)){
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.MODEL_YEAR_DROPDOWN,
													  EventCreationSQLIF.MODEL_YEAR_LIST_DD,
													  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
													  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN, 
													  null );
					inList.add(obj);
				}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DROPDOWN)){
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DROPDOWN,
							  EventCreationSQLIF.VEHICLE_MTO_DD,
							  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
							  ApplicationConstantsIF.APP_CONSTANTS.CODE_DESC_TEXT_COLUMN, 
							  null);
					inList.add(obj);
				}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.MARKET_DROPDOWN)){
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.MARKET_DROPDOWN,
							  EventCreationSQLIF.MARKET_DD,
							  ApplicationConstantsIF.APP_CONSTANTS.PROD_DESTN_CODE_COLUMN,
							  ApplicationConstantsIF.APP_CONSTANTS.PROD_DESTN_NAME_COLUMN, 
							  null);
					inList.add(obj);
				}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.PLANT_CODE_DROPDOWN)){
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.PLANT_CODE_DROPDOWN,
							  EventCreationSQLIF.PLANT_MTO_DD,
							  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
							  ApplicationConstantsIF.APP_CONSTANTS.CODE_DESC_TEXT_COLUMN, 
							  null);
					inList.add(obj);
				}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.CATEGORY_DROPDOWN)){
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.CATEGORY_DROPDOWN,
							  EventCreationSQLIF.CATEGORY_DD,
							  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
							  ApplicationConstantsIF.APP_CONSTANTS.CODE_DESC_TEXT_COLUMN, 
							  null);
					inList.add(obj);
				}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.GRADE_DROPDOWN)){
					if(null != m_mtoSearchDVO.getM_strModelYear() && !m_mtoSearchDVO.getM_strModelYear().isEmpty() 
							&& !m_mtoSearchDVO.getM_strModelYear().equalsIgnoreCase("0")){
						sqlWhereClause.append(" MDL.MODEL_YEAR_DATE = ").append(m_mtoSearchDVO.getM_strModelYear()).append(" AND ");
					}
					if(null != m_mtoSearchDVO.getM_strVehicle() && !m_mtoSearchDVO.getM_strVehicle().isEmpty()){
						sqlWhereClause.append(" MDL.VEHICLE_MODEL_CODE = '").append(m_mtoSearchDVO.getM_strVehicle()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strModel() && !m_mtoSearchDVO.getM_strModel().isEmpty()){
						sqlWhereClause.append(" MDL.TGT_MODEL_DEV_CODE = '").append(m_mtoSearchDVO.getM_strModel()).append("' AND ");
					}
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.GRADE_DROPDOWN,
							  EventCreationSQLIF.GRADE_DD.replace("--WHERE_CONDITIONS--", sqlWhereClause.toString()),
							  ApplicationConstantsIF.APP_CONSTANTS.PRODUCT_GRADE_CODE_COLUMN,
							  ApplicationConstantsIF.APP_CONSTANTS.PRODUCT_GRADE_CODE_COLUMN, 
							  null);
					inList.add(obj);
				}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.DOORS_DROPDOWN)){
					if(null != m_mtoSearchDVO.getM_strModelYear() && !m_mtoSearchDVO.getM_strModelYear().isEmpty() 
							&& !m_mtoSearchDVO.getM_strModelYear().equalsIgnoreCase("0")){
						sqlWhereClause.append(" MDL.MODEL_YEAR_DATE = ").append(m_mtoSearchDVO.getM_strModelYear()).append(" AND ");
					}
					if(null != m_mtoSearchDVO.getM_strVehicle() && !m_mtoSearchDVO.getM_strVehicle().isEmpty()){
						sqlWhereClause.append(" MDL.VEHICLE_MODEL_CODE = '").append(m_mtoSearchDVO.getM_strVehicle()).append("' AND ");
					}
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.DOORS_DROPDOWN,
							  EventCreationSQLIF.DOOR_QTY_DD.replace("--WHERE_CONDITIONS--", sqlWhereClause.toString()),
							  ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DOOR_QTY_COLUMN,
							  ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DOOR_QTY_COLUMN, 
							  null);
					inList.add(obj);
				}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.MODEL_DROPDOWN)){
					if(null != m_mtoSearchDVO.getM_strModelYear() && !m_mtoSearchDVO.getM_strModelYear().isEmpty() 
							&& !m_mtoSearchDVO.getM_strModelYear().equalsIgnoreCase("0")){
						sqlWhereClause.append(" MDL.MODEL_YEAR_DATE = ").append(m_mtoSearchDVO.getM_strModelYear()).append(" AND ");
					}
					if(null != m_mtoSearchDVO.getM_strVehicle() && !m_mtoSearchDVO.getM_strVehicle().isEmpty()){
						sqlWhereClause.append(" MDL.VEHICLE_MODEL_CODE = '").append(m_mtoSearchDVO.getM_strVehicle()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strPlant() && !m_mtoSearchDVO.getM_strPlant().isEmpty()){
						sqlWhereClause.append(" MDL.TGT_PLANT_LOC_CODE = '").append(m_mtoSearchDVO.getM_strPlant()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strCategory() && !m_mtoSearchDVO.getM_strCategory().isEmpty()){
						sqlWhereClause.append(" MDL.MODEL_CAT_CODE = '").append(m_mtoSearchDVO.getM_strCategory()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strDoorQty() && !m_mtoSearchDVO.getM_strDoorQty().isEmpty()){
						sqlWhereClause.append(" MDL.VEHICLE_DOOR_QTY = '").append(m_mtoSearchDVO.getM_strDoorQty()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strTargetMarket() && !m_mtoSearchDVO.getM_strTargetMarket().isEmpty()){
						sqlWhereClause2.append(" AND TYP.PROD_DESTN_CODE = '").append(m_mtoSearchDVO.getM_strTargetMarket()).append("' ");
					}
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.MODEL_DROPDOWN,
							  EventCreationSQLIF.MODEL_MTO_DD.replace("--WHERE_CONDITIONS--", sqlWhereClause.toString())
							  	.replace("--DEST_WHERE_CONDITION--", sqlWhereClause2.toString()),
							  ApplicationConstantsIF.APP_CONSTANTS.TGT_MODEL_DEV_CODE_COLUMN,
							  ApplicationConstantsIF.APP_CONSTANTS.TGT_MODEL_DEV_CODE_COLUMN, 
							  null);
					inList.add(obj);
				}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN)){
					if(null != m_mtoSearchDVO.getM_strModelYear() && !m_mtoSearchDVO.getM_strModelYear().isEmpty() 
							&& !m_mtoSearchDVO.getM_strModelYear().equalsIgnoreCase("0")){
						sqlWhereClause.append(" MDL.MODEL_YEAR_DATE = ").append(m_mtoSearchDVO.getM_strModelYear()).append(" AND ");
					}
					if(null != m_mtoSearchDVO.getM_strVehicle() && !m_mtoSearchDVO.getM_strVehicle().isEmpty()){
						sqlWhereClause.append(" MDL.VEHICLE_MODEL_CODE = '").append(m_mtoSearchDVO.getM_strVehicle()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strPlant() && !m_mtoSearchDVO.getM_strPlant().isEmpty()){
						sqlWhereClause.append(" MDL.TGT_PLANT_LOC_CODE = '").append(m_mtoSearchDVO.getM_strPlant()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strModel() && !m_mtoSearchDVO.getM_strModel().isEmpty()){
						sqlWhereClause.append(" MDL.TGT_MODEL_DEV_CODE = '").append(m_mtoSearchDVO.getM_strModel()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strCategory() && !m_mtoSearchDVO.getM_strCategory().isEmpty()){
						sqlWhereClause.append(" MDL.MODEL_CAT_CODE = '").append(m_mtoSearchDVO.getM_strCategory()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strDoorQty() && !m_mtoSearchDVO.getM_strDoorQty().isEmpty()){
						sqlWhereClause.append(" MDL.VEHICLE_DOOR_QTY = '").append(m_mtoSearchDVO.getM_strDoorQty()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strTargetMarket() && !m_mtoSearchDVO.getM_strTargetMarket().isEmpty()){
						sqlWhereClause.append(" TYP.PROD_DESTN_CODE = '").append(m_mtoSearchDVO.getM_strTargetMarket()).append("' AND ");
					}
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN,
							  EventCreationSQLIF.TYPE_MTO_DD.replace("--WHERE_CONDITIONS--", sqlWhereClause.toString()),
							  ApplicationConstantsIF.APP_CONSTANTS.MTC_TYPE_COLUMN,
							  ApplicationConstantsIF.APP_CONSTANTS.MTC_TYPE_COLUMN, 
							  null);
					inList.add(obj);
				}
				if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN)){
					if(null != m_mtoSearchDVO.getM_strModelYear() && !m_mtoSearchDVO.getM_strModelYear().isEmpty() 
							&& !m_mtoSearchDVO.getM_strModelYear().equalsIgnoreCase("0")){
						sqlWhereClause.append(" MDL.MODEL_YEAR_DATE = ").append(m_mtoSearchDVO.getM_strModelYear()).append(" AND ");
					}
					if(null != m_mtoSearchDVO.getM_strVehicle() && !m_mtoSearchDVO.getM_strVehicle().isEmpty()){
						sqlWhereClause.append(" MDL.VEHICLE_MODEL_CODE = '").append(m_mtoSearchDVO.getM_strVehicle()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strPlant() && !m_mtoSearchDVO.getM_strPlant().isEmpty()){
						sqlWhereClause.append(" MDL.TGT_PLANT_LOC_CODE = '").append(m_mtoSearchDVO.getM_strPlant()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strModel() && !m_mtoSearchDVO.getM_strModel().isEmpty()){
						sqlWhereClause.append(" MDL.TGT_MODEL_DEV_CODE = '").append(m_mtoSearchDVO.getM_strModel()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strCategory() && !m_mtoSearchDVO.getM_strCategory().isEmpty()){
						sqlWhereClause.append(" MDL.MODEL_CAT_CODE = '").append(m_mtoSearchDVO.getM_strCategory()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strDoorQty() && !m_mtoSearchDVO.getM_strDoorQty().isEmpty()){
						sqlWhereClause.append(" MDL.VEHICLE_DOOR_QTY = '").append(m_mtoSearchDVO.getM_strDoorQty()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strTargetMarket() && !m_mtoSearchDVO.getM_strTargetMarket().isEmpty()){
						sqlWhereClause.append(" TYP.PROD_DESTN_CODE = '").append(m_mtoSearchDVO.getM_strTargetMarket()).append("' AND ");
					}
					if(null != m_mtoSearchDVO.getM_strType() && !m_mtoSearchDVO.getM_strType().isEmpty()){
						sqlWhereClause.append(" OPT.MTC_TYPE = '").append(m_mtoSearchDVO.getM_strType()).append("' AND ");
					}
					obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN,
							  EventCreationSQLIF.OPTION_MTO_DD.replace("--WHERE_CONDITIONS--", sqlWhereClause.toString()),
							  ApplicationConstantsIF.APP_CONSTANTS.MTC_OPTION_COLUMN,
							  ApplicationConstantsIF.APP_CONSTANTS.MTC_OPTION_COLUMN, 
							  null);
					inList.add(obj);
				}
			}
			abstractDVO.setObject(inList);
			requestDVO.setM_abstractDVO(abstractDVO);
			responseDVO = eventCreationService.populateDropdown(requestDVO);
			LinkedHashMap<String,LinkedHashMap<Object,Object>> outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.MODEL_YEAR_DROPDOWN)){
			m_hmapMTOModelYear = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.MODEL_YEAR_DROPDOWN);
			}
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DROPDOWN)){
			m_hmapMTOVehicle = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DROPDOWN);
			}
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.MARKET_DROPDOWN)){
			m_hmapMTOMarket = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.MARKET_DROPDOWN);
			}
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.PLANT_CODE_DROPDOWN)){
			m_hmapMTOPlant = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.PLANT_CODE_DROPDOWN);
			}
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.CATEGORY_DROPDOWN)){
			m_hmapMTOCategory = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.CATEGORY_DROPDOWN);
			}
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.GRADE_DROPDOWN)){
			m_hmapMTOGrade = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.GRADE_DROPDOWN);
			}
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.DOORS_DROPDOWN)){
			m_hmapMTODoors = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.DOORS_DROPDOWN);
			}
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.MODEL_DROPDOWN)){
			m_hmapMTOModel = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.MODEL_DROPDOWN);
			}
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN)){
			m_hmapMTOType = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN);
			}
			if(dropDowns.contains(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN)){
			m_hmapMTOOption = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN);
			}
			if(null != m_mtoSearchDVO.getM_strModelYear() && m_mtoSearchDVO.getM_strModelYear().equalsIgnoreCase("0")){
				m_mtoSearchDVO.setM_strModelYear("");
        	}
			m_mtoSearchDVO.setM_strTargetMarket(null);
	}

	public String deleteSelectedFEM(){
		boolean isSuccess = false;
		RequestDVO requestDVO = new RequestDVO();
		String returnPage = null;
		try{
			requestDVO.setM_abstractDVO(m_selectedFEMLink);
			isSuccess = eventCreationService.deleteFrameEnginMissionLink(requestDVO);
			if(isSuccess){
				EventDVO eventDVO = new EventDVO();
				eventDVO.setM_strEventName(m_strEventName);
				eventDVO.setM_nEventRevision(m_nEventRevision);
				eventDVO.setM_strEventDesc(m_strEventDesc);
				eventDVO.setM_strEventType(m_strEventType);
				requestDVO.setM_abstractDVO(eventDVO);
				populateFrameEngineMissionLinks(requestDVO);
				returnPage = "createEventDetails?faces-redirect=true"; 
				
			} else {
				addMessage(FacesMessage.SEVERITY_INFO, "Unable to update the record", null, action.equals("Delete")?MESSAGE_ID_FEM_LINKS:MESSAGE_ID_CREATE_EVENT_DETAILS);
			}
		} catch(ApplicationException e){
			handleApplicationException(e,action.equals("Delete")?MESSAGE_ID_FEM_LINKS:MESSAGE_ID_CREATE_EVENT_DETAILS);
		}catch(Exception ex){
			handleSystemException(ex,action.equals("Delete")?MESSAGE_ID_FEM_LINKS:MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return returnPage;
	}
	
	public String saveFEMLink(boolean doClose){
		boolean isSuccess = false;
		String returnPage = null;
		RequestDVO requestDVO = instantiateRequestDVO();
		HashMapDVO hmapDVO = new HashMapDVO();
		HashMap hmap = new HashMap();
		hmap.put(ApplicationConstantsIF.HMAP_KEY.NEW_FEM_LINK_DETAILS, m_addUpdateFEMDVO);
		hmap.put(ApplicationConstantsIF.HMAP_KEY.OLD_FEM_LINK_DETAILS, m_selectedFEMLink);
		hmap.put(ApplicationConstantsIF.HMAP_KEY.TASK, isAddOperation ? "ADD" : "UPDATE");
		hmapDVO.setM_hmpMap(hmap);
		try{
			requestDVO.setM_abstractDVO(hmapDVO);
			isSuccess = eventCreationService.saveFEMLink(requestDVO);
			if(isSuccess){
				if(isAddOperation)
					addMessage(FacesMessage.SEVERITY_INFO, "Record added succesfully", null, null);
				else
					addMessage(FacesMessage.SEVERITY_INFO, "Record updated successfully", null, null);
				EventDVO eventDVO = new EventDVO();
				eventDVO.setM_strEventName(m_strEventName);
				eventDVO.setM_nEventRevision(m_nEventRevision);
				eventDVO.setM_strEventDesc(m_strEventDesc);
				eventDVO.setM_strEventType(m_strEventType);
				requestDVO.setM_abstractDVO(eventDVO);
				populateFrameEngineMissionLinks(requestDVO);
			} else {
				if(isAddOperation)
					addMessage(FacesMessage.SEVERITY_INFO, "Unable to add the record", null, null);
				else
					addMessage(FacesMessage.SEVERITY_INFO, "Unable to update the record", null, null);
			}
			if(doClose){
				if(isSuccess)
					returnPage = "createEventDetails?faces-redirect=true";
			} else{
				if(isSuccess){
					// Apply behaves same as OK - navigate back to createEventDetails
					returnPage = "createEventDetails?faces-redirect=true";
				}
				if(isAddOperation){
					isAddOperation = false;
				}
			}
			
		} catch(ApplicationException e){
			handleApplicationException(e,MESSAGE_ID_FEM_LINKS);
		}catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_FEM_LINKS);
		}
		return returnPage;
	}
	
	private boolean validateFEMLinkValues(){
		boolean isValid = false;
		if( Utility.isStringNullOrEmpty(m_addUpdateFEMDVO.getM_FrameMTO().getM_strDisplayName())) {
			addMessage(FacesMessage.SEVERITY_WARN, "If Frame Link is specified, it must be selected from the list of available links", null, MESSAGE_ID_FEM_LINKS);
		} else if(null == m_addUpdateFEMDVO.getM_EngineMTO().getM_strDisplayName() || !m_hmapEngineMTO.containsKey(m_addUpdateFEMDVO.getM_EngineMTO().getM_strDisplayName())){
			addMessage(FacesMessage.SEVERITY_WARN, "If Engine Link is specified, it must be selected from the list of available links", null, MESSAGE_ID_FEM_LINKS);
		} else if(null == m_addUpdateFEMDVO.getM_MissionMTO().getM_strDisplayName() || !m_hmapMissionMTO.containsKey(m_addUpdateFEMDVO.getM_MissionMTO().getM_strDisplayName())){
			addMessage(FacesMessage.SEVERITY_WARN, "If Mission Link is specified, it must be selected from the list of available links", null, MESSAGE_ID_FEM_LINKS);
		} else {
			isValid = true;
		}
		return isValid;
	}
	
	public void onMTOChange(String mtoType){
		String selectedValue = null;
		MTODVO mto = new MTODVO();
		HashMap<String , Object> detailMap = new HashMap<String, Object>();
		if(null != mtoType && mtoType.equalsIgnoreCase("FRAME")){
			if(Utility.isStringNullOrEmpty(m_strSelectedFrameMTO)){
				m_addUpdateFEMDVO.setM_FrameMTO(createEmptyMTO());
			} else {
				m_addUpdateFEMDVO.setM_FrameMTO(getMTODetails(m_strSelectedFrameMTO , m_hmapFrameDetailMTO));
			}
		} else if(null != mtoType && mtoType.equalsIgnoreCase("ENGINE")){
			if(Utility.isStringNullOrEmpty(m_strSelectedEngineMTO)){
				m_addUpdateFEMDVO.setM_EngineMTO(createEmptyMTO());
			} else {
				m_addUpdateFEMDVO.setM_EngineMTO(getMTODetails(m_strSelectedEngineMTO , m_hmapEngineDetailMTO));
			}
		} else if(null != mtoType && mtoType.equalsIgnoreCase("MISSION")){
			if(Utility.isStringNullOrEmpty(m_strSelectedMissionMTO)){
				m_addUpdateFEMDVO.setM_MissionMTO(createEmptyMTO());
			} else {
				m_addUpdateFEMDVO.setM_MissionMTO(getMTODetails(m_strSelectedMissionMTO , m_hmapMissionDetailMTO));
			}
		}
	}
	
	/**
	 * Creates an empty MTODVO with empty string values instead of null
	 * to avoid NOT NULL constraint violations in the database.
	 */
	private MTODVO createEmptyMTO(){
		MTODVO mto = new MTODVO();
		mto.setM_strPlant("");
		mto.setM_strModel("");
		mto.setM_strType("");
		mto.setM_strOption("");
		return mto;
	}
	
	
	private MTODVO getMTODetails(String selectedValue , HashMap<String , Object> hmapMTO){
		MTODVO mto = new MTODVO();
		if(Utility.isStringNullOrEmpty(selectedValue) || hmapMTO == null || !hmapMTO.containsKey(selectedValue)){
			return mto;
		}
		HashMap<String , Object> detailMap = new HashMap<String, Object>();
		detailMap = (HashMap<String, Object>) hmapMTO.get(selectedValue);
		if(detailMap == null){
			return mto;
		}
		mto.setM_strPlant(String.valueOf(detailMap.get(ApplicationConstantsIF.APP_CONSTANTS.TGT_PLANT_LOC_CODE_COLUMN)));
		mto.setM_strModel(String.valueOf(detailMap.get(ApplicationConstantsIF.APP_CONSTANTS.TGT_MODEL_DEV_CODE_COLUMN)));
		mto.setM_strType(String.valueOf(detailMap.get(ApplicationConstantsIF.APP_CONSTANTS.MTC_TYPE_COLUMN)));
		mto.setM_strOption(String.valueOf(detailMap.get(ApplicationConstantsIF.APP_CONSTANTS.MTC_OPTION_COLUMN)));
		return mto;
	}
	
	public void displayConfirmDialogRequestedApplication(String action){
		m_strActionApplication = action;
		boolean b_DisplayConfirmDialog = true;
		try{
		if("REQAPP".equals(m_strActionApplication)){
			List<String> dropDowns = new ArrayList<String>();
			
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.MODEL_YEAR_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.MARKET_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.PLANT_CODE_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.CATEGORY_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.GRADE_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.DOORS_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.MODEL_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN);
			populateMTOLookupDropdowns(dropDowns);
			RequestContext.getCurrentInstance().update("searchMTOLookup");
			RequestContext.getCurrentInstance().execute("PF('searchMTOLookup').show();");
		}else{
			if(m_strActionApplication.equalsIgnoreCase("OK") || m_strActionApplication.equalsIgnoreCase("Apply")){
				if(validateAddNewMto()){
					m_strConfirmationMsgApplication = "Are you sure you want to add this record ?";
					RequestContext.getCurrentInstance().execute("PF('confirmDialogApplicationOkApply').show();");
				}
			} else if(m_strActionApplication.equalsIgnoreCase("Cancel")) {
				m_strConfirmationMsgApplication = "Are you sure you want to cancel ?";
				RequestContext.getCurrentInstance().execute("PF('confirmDialogApplicationCancel').show();");
			} else if(m_strActionApplication.equalsIgnoreCase("Delete")) {
				if(m_bApplicationEditFlag){
					m_strConfirmationMsgApplication = "Are you sure you want to delete the record ?";
					RequestContext.getCurrentInstance().execute("PF('confirmDialogApplicationDelete').show();");
				}else{
					b_DisplayConfirmDialog = false;
					addMessage(FacesMessage.SEVERITY_WARN, "You cannot delete a new record", null, MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
				}
				
			}
			
		}
		}catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		}
		
	}
	public void lookupMTO(){
		try{
			List<String> dropDowns = new ArrayList<String>();
			
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.MODEL_YEAR_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.VEHICLE_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.MARKET_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.PLANT_CODE_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.CATEGORY_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.GRADE_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.DOORS_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.MODEL_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.TYPE_DROPDOWN);
			dropDowns.add(ApplicationConstantsIF.APP_CONSTANTS.OPTION_DROPDOWN);
			populateMTOLookupDropdowns(dropDowns);
			RequestContext.getCurrentInstance().update("searchMTOLookup");
			RequestContext.getCurrentInstance().execute("PF('searchMTOLookup').show();");
		}catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		}
		
	}
	
	public void resetMTOFilters(){
		m_mtoSearchDVO = new MTOSearchDVO();
	}
	
	public void assignSelectedMTO(){
		if(m_strMTOSearchType.equalsIgnoreCase("FRAME")){
			m_addUpdateFEMDVO.setM_FrameMTO(getSelectedMTODetail());
			m_strSelectedFrameMTO = getSelectedMTODetail().getM_strDisplayName();
		}
		else if(m_strMTOSearchType.equalsIgnoreCase("ENGINE")){
			m_addUpdateFEMDVO.setM_EngineMTO(getSelectedMTODetail());
			m_strSelectedEngineMTO = getSelectedMTODetail().getM_strDisplayName();
		}
		else if(m_strMTOSearchType.equalsIgnoreCase("MISSION")){
			m_addUpdateFEMDVO.setM_MissionMTO(getSelectedMTODetail());
			m_strSelectedMissionMTO = getSelectedMTODetail().getM_strDisplayName();
		}
	}
	
	private MTODVO getSelectedMTODetail() {
		MTODVO mto = new MTODVO();
		mto.setM_strPlant(m_selectedMTO.getM_strPlant());
		mto.setM_strModel(m_selectedMTO.getM_strModel());
		mto.setM_strType(m_selectedMTO.getM_strType());
		mto.setM_strOption(m_selectedMTO.getM_strOption());
		return mto;
	}

	private void addUpdateNewEvent(boolean isFrozen) throws ApplicationException{
		RequestDVO requestDVO = instantiateRequestDVO();
		EventDVO eventDVO = new EventDVO();
		eventDVO.setM_strEventName(m_strEventName);
		eventDVO.setM_strEventDesc(m_strEventDesc);
		eventDVO.setM_nEventRevision(m_nEventRevision);
		if(m_bIsCreateEvent && "MPCE".equals(m_strEventType)){
			m_strEventYear = m_strMassProdYear;
		}
		
		if("BUCE".equals(m_strEventType) && !m_bLoaded){
			if(null != m_strAvailableActualEvents && !ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE.equals(m_strAvailableActualEvents)){
		    	int nAvailableActualEventsRev = Integer.parseInt(((LinkedHashMap)(m_hmapAvailableActualEventsDtls.get(m_strAvailableActualEvents))).
		    	get(ApplicationConstantsIF.APP_CONSTANTS.EVENT_REV_NO_COLUMN).toString());
		    	eventDVO.setM_nAvailableActualEventsRevision(nAvailableActualEventsRev);
		    }
			if(null != m_strAvailableBudgetEvents && !ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE.equals(m_strAvailableBudgetEvents)){
		    	int nAvailableBudgetEventsRev = Integer.parseInt(((LinkedHashMap)(m_hmapAvailableBudgetEventsDtls.get(m_strAvailableBudgetEvents))).
		    	get(ApplicationConstantsIF.APP_CONSTANTS.EVENT_REV_NO_COLUMN).toString());
		    	eventDVO.setM_nAvailableBudgetEventsRevision(nAvailableBudgetEventsRev);
		    }
			//set avaiable IPS budget event rev no
			if(null != m_strAvailableIPSBudgetEvents && !ApplicationConstantsIF.APP_CONSTANTS.DEFAULT_SELECT_OPTION_VALUE.equals(m_strAvailableIPSBudgetEvents)){
		    	int nAvailableIPSBudgetEventsRev = Integer.parseInt(((LinkedHashMap)(m_hmapAvailableIPSBudgetEventsDtls.get(m_strAvailableIPSBudgetEvents))).
		    	get(ApplicationConstantsIF.APP_CONSTANTS.EVENT_REV_NO_COLUMN).toString());
		     	eventDVO.setM_nAvailableIPSBudgetEventsRevision(nAvailableIPSBudgetEventsRev);
		    }
			eventDVO.setM_nBudgetMonth(m_nBudgetMonth);
			eventDVO.setM_dateCostEffDate(m_dateCostEffDate);
			eventDVO.setM_dateBudgetEffDate(m_dateBudgetEffDate);
		}
		eventDVO.setM_strEventType(m_strEventType);
		eventDVO.setM_bConvCurrForEvent(m_bConvCurrForEvent);
		eventDVO.setM_bE2event(m_bE2event);
		eventDVO.setM_bExcludeEventPopupList(m_bExcludeEventPopupList);
		eventDVO.setM_bGenAmortizationVol(m_bGenAmortizationVol);
		eventDVO.setM_strEventCreationYear(m_strEventYear);
		eventDVO.setM_strPartSource(m_strPartSource);
		/**
		 * Project Id: PR03601 CART 2 Phase 2.
		 * Changes Done: Commenting the Frame, Engine and Mission dates. Passing as null to SP.(Have also removed off the feilds from the UI)
		 * Added two new params Begin Date and End Date. 
		 */
		
		eventDVO.setM_strBeginDate(m_strBeginDate);
		eventDVO.setM_strEndDate(m_strEndDate);
		eventDVO.setM_strAvailableActualEvents(m_strAvailableActualEvents!=null ? m_strAvailableActualEvents.split("@_@")[0] : "");//Changes made to handle multiple revisions.
		eventDVO.setM_strAvailableBudgetEvents(m_strAvailableBudgetEvents!=null ? m_strAvailableBudgetEvents.split("@_@")[0] : "");//Changes made to handle multiple revisions.
		//setipsbudget event for ips budget
		eventDVO.setM_strAvailableIPSBudgetEvents(m_strAvailableIPSBudgetEvents!=null ? m_strAvailableIPSBudgetEvents.split("@_@")[0] : "");
		eventDVO.setM_bIsEventLoaded(m_bLoaded);
		eventDVO.setM_boolIsFrozen(isFrozen);
		requestDVO.setM_abstractDVO(eventDVO);
		eventCreationService.createUpdateEvent(requestDVO);
		
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method saves or updates the details for an 'E2 To Actual' event
	 * @throws ApplicationException
	 */
	private void addUpdateE2aEvent(boolean isFrozen) throws ApplicationException{
		
		RequestDVO requestDVO = instantiateRequestDVO();
		ResponseDVO responseDVO = null;
		EventDVO eventDVO = new EventDVO();
		eventDVO.setM_strEventName(m_strE2aEventName);
		eventDVO.setM_strEventDesc(m_strE2aEventDesc);
		eventDVO.setM_nEventRevision(m_nE2aEventRevision);
		eventDVO.setM_strEventType(m_strE2aEventType);
		
		String returnMessage = "";

		if("e2ce".equalsIgnoreCase(m_strE2aEventType)){
			m_strEventYear = m_bIsCreateEvent ? m_strE2aYear : m_strE2aEventName.substring(0, 4);
		}
		eventDVO.setM_strEventCreationYear(m_strEventYear);
		eventDVO.setM_bIsEventLoaded(m_bLoaded);
		eventDVO.setM_boolIsFrozen(isFrozen);
		
		if(m_actEventSelectedOnDbClk!=null){
			eventDVO.setM_nActEventRevisionForE2a(m_actEventSelectedOnDbClk.getM_nEventRevision());
			eventDVO.setM_strActEventNameForE2a(m_actEventSelectedOnDbClk.getM_strEventName());
		}
			
		if(m_nmEventSelectedOnDbClk!=null){
			eventDVO.setM_nNmEventRevisionForE2a(m_nmEventSelectedOnDbClk.getM_nEventRevision()==null ? 0 : m_nmEventSelectedOnDbClk.getM_nEventRevision());
			eventDVO.setM_strNmEventNameForE2a(m_nmEventSelectedOnDbClk.getM_strEventName());
		}
		
		requestDVO.setM_abstractDVO(eventDVO);
		responseDVO = eventCreationService.createUpdateE2aEvent(requestDVO);
		if(null != responseDVO){
			HashMapDVO hmapDVO = (HashMapDVO) responseDVO.getM_abstractDVO();
			
			if(null != hmapDVO){
				HashMap hmap = hmapDVO.getM_hmpMap();
				boolean isSuccess = ((Boolean)hmap.get(ApplicationConstantsIF.APP_CONSTANTS.IS_SUCCESS)).booleanValue();
				returnMessage = (String) ((null != hmap.get(ApplicationConstantsIF.APP_CONSTANTS.RETURN_MESSAGE)) ?
						hmap.get(ApplicationConstantsIF.APP_CONSTANTS.RETURN_MESSAGE) : "");
				
				if(isSuccess){
					if((null != m_strActionEvent && m_strActionEvent.equalsIgnoreCase("Apply"))){
						if(m_bIsCreateEvent)
							addMessage(FacesMessage.SEVERITY_INFO, "Event created successfully", "", null);
						else
							addMessage(FacesMessage.SEVERITY_INFO, "Event updated successfully", "", null);
					}
				}
				else{
					addMessage(FacesMessage.SEVERITY_ERROR, "Unable to add the record."+returnMessage, "", null);
				}
			}
			else{
				addMessage(FacesMessage.SEVERITY_ERROR, "Unable to add the record."+returnMessage, "" , null);
			}
		}
	}
	
	public String performEventActivity(){
		try{
		if(m_strActionEvent.equalsIgnoreCase("Apply")){
			boolean isFrozen =false;
			String returnStr = null;//reload the screen as filter on Requested App tab to work.
			if(m_bLoaded){
				isFrozen = checkEventFreezeConditions();
				m_bFreezed = isFrozen;
				addUpdateNewEvent(isFrozen);
				RequestContext.getCurrentInstance().update("eventCreationDetailsFormId");
				RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView");
				returnStr = "createEventDetails?faces-redirect=true";
				
				
			}else{
				if(m_bolIsIPSUser && m_strEventType!=null && "MPCE".equals(m_strEventType)){
					addPartCostSourceForIPS();
				}
				addUpdateNewEvent(isFrozen);
			}
			return returnStr;
		}else if(m_strActionEvent.equalsIgnoreCase("OK")){
			boolean isFrozen =false;
			if(m_bLoaded){
				isFrozen = checkEventFreezeConditions();
				m_bFreezed = isFrozen;
				addUpdateNewEvent(isFrozen);

				FacesContext facesContext = FacesContext.getCurrentInstance();
				SearchEventBackingBean searchEventBackingBean = (SearchEventBackingBean) facesContext.getApplication()
				    .getVariableResolver().resolveVariable(facesContext, "searchEventBackingBean");
				
				EventDVO eventDVO = eventSearchDVO;
				
				if(m_bIsCreateModify){
					m_bIsCreateModify=false;
					return "index?faces-redirect=true";}
				else
				return searchEventBackingBean.returnToSearchScreen(eventDVO);
				
			}else{
				if(m_bolIsIPSUser && m_strEventType!=null && "MPCE".equals(m_strEventType)){
					addPartCostSourceForIPS();
				}
				addUpdateNewEvent(isFrozen);
				if(m_bIsCreateEvent){
					return "index?faces-redirect=true";
				}else{

					FacesContext facesContext = FacesContext.getCurrentInstance();
					SearchEventBackingBean searchEventBackingBean = (SearchEventBackingBean) facesContext.getApplication()
					    .getVariableResolver().resolveVariable(facesContext, "searchEventBackingBean");
					
					EventDVO eventDVO = eventSearchDVO;
					
					if(m_bIsCreateModify){
						m_bIsCreateModify=false;
						return "index?faces-redirect=true";}
					else
					return searchEventBackingBean.returnToSearchScreen(eventDVO);
				}
			}
			
		}else if(m_strActionEvent.equalsIgnoreCase("Cancel")) {
			if(m_bIsCreateEvent){
				return "index?faces-redirect=true";
			}else{
				FacesContext facesContext = FacesContext.getCurrentInstance();
				SearchEventBackingBean searchEventBackingBean = (SearchEventBackingBean) facesContext.getApplication()
				    .getVariableResolver().resolveVariable(facesContext, "searchEventBackingBean");
				
				EventDVO eventDVO = eventSearchDVO;
				
				if(m_bIsCreateModify){
					m_bIsCreateModify=false;
					return "index?faces-redirect=true";}
				else
				return searchEventBackingBean.returnToSearchScreen(eventDVO);
			}
			
		}else if(m_strActionEvent.equalsIgnoreCase("Delete")) {
			deleteEvent();
			return "index?faces-redirect=true";
		}
		}catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_CREATE_EVENT_DETAILS);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		return null;
	}
	
	public String onSearchEventLinkClicked(){
		
			FacesContext facesContext = FacesContext.getCurrentInstance();
			SearchEventBackingBean searchEventBackingBean = (SearchEventBackingBean) facesContext.getApplication()
			    .getVariableResolver().resolveVariable(facesContext, "searchEventBackingBean");
			
			EventDVO eventDVO = eventSearchDVO;
			m_strE2aYear = "";
			m_strE2aCustomID = "";
			m_strE2aEventName = "";
			m_strE2aEventType = "";
			m_strE2aEventDesc = "";
			m_bDescriptionEditable = false;
			m_bFreezed = false;
			return searchEventBackingBean.returnToSearchScreen(eventDVO);
	}

	
	public void onMTODDChange(String dropDowns){
		List<String> dropDownList = new ArrayList<String>();
		try{
		String vmc = m_mtoSearchDVO.getM_strVehicle();
		String plant = m_mtoSearchDVO.getM_strPlant();
		String category = m_mtoSearchDVO.getM_strCategory();
		String market = m_mtoSearchDVO.getM_strTargetMarket();
		String[] dropDownArray = dropDowns != null ? dropDowns.split(",") : new String[]{};
		for(String dropDown : dropDownArray){
			dropDownList.add(dropDown);
		}
		setSelectedMTOFilterKeys();
		populateMTOLookupDropdowns(dropDownList);
		resetSelectedMTOFilterValues(vmc , plant , category , market);
		}catch (ApplicationException e) {
			handleApplicationException(e, MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		} catch(Exception ex){
			handleSystemException(ex,MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
		}
	}
	
	private void resetSelectedMTOFilterValues(String vmc, String plant,
			String category , String market) {
		m_mtoSearchDVO.setM_strVehicle(vmc);
		m_mtoSearchDVO.setM_strPlant(plant);
		m_mtoSearchDVO.setM_strCategory(category);
		m_mtoSearchDVO.setM_strTargetMarket(null);
	}


	private void setSelectedMTOFilterKeys() {
		if(null != m_hmapMTOVehicle   && m_hmapMTOVehicle.containsKey(m_mtoSearchDVO.getM_strVehicle())){
			m_mtoSearchDVO.setM_strVehicle(String.valueOf(m_hmapMTOVehicle.get(m_mtoSearchDVO.getM_strVehicle())));
		}
		if(null != m_hmapMTOPlant   && m_hmapMTOPlant.containsKey(m_mtoSearchDVO.getM_strPlant())){
			m_mtoSearchDVO.setM_strPlant(String.valueOf(m_hmapMTOPlant.get(m_mtoSearchDVO.getM_strPlant())));
		}
		if(null != m_hmapMTOCategory   && m_hmapMTOCategory.containsKey(m_mtoSearchDVO.getM_strCategory())){
			m_mtoSearchDVO.setM_strCategory(String.valueOf(m_hmapMTOCategory.get(m_mtoSearchDVO.getM_strCategory())));
		}
		if(null != m_hmapMTOMarket   && m_hmapMTOMarket.containsKey(m_mtoSearchDVO.getM_strTargetMarket())){
			m_mtoSearchDVO.setM_strTargetMarket(String.valueOf(m_hmapMTOMarket.get(m_mtoSearchDVO.getM_strTargetMarket())));
		}
	}

	public void deleteSelectedApplicationClicked(){
		if(!(null==m_RequestedApplDetailsDVO || m_lRequestedApplList==null || m_lRequestedApplList.size()==0)){
			RequestContext.getCurrentInstance().execute("PF('confirmDialogDeleteApp').show();");
		}else{
			addMessage(FacesMessage.SEVERITY_INFO, "Please select a record", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
	}
	
	private boolean checkEventFreezeConditions() throws ApplicationException{
		RequestDVO requestDVO = new RequestDVO();
		ResponseDVO responseDVO = null;
		EventDVO eventDVO = new EventDVO();
		boolean bFreezed = false;
		ArrayList<String> activityCodeList = new ArrayList<String>();
		eventDVO.setM_strEventName("e2ce".equalsIgnoreCase(m_strE2aEventType) ? m_strE2aEventName : m_strEventName);
		eventDVO.setM_nEventRevision("e2ce".equalsIgnoreCase(m_strE2aEventType) ? m_nE2aEventRevision :m_nEventRevision);
		requestDVO.setM_abstractDVO(eventDVO);
		
			responseDVO = eventCreationService.getEventSecurityCode(requestDVO);
			activityCodeList = (ArrayList<String>)((ListDVO)responseDVO.getM_abstractDVO()).getList();
			for (String activityCode : activityCodeList) {
				if("EE".equals(activityCode)){
					bFreezed = true;
				}
			}
			
		m_bFreezed = bFreezed;
		return bFreezed;
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method is called to validate the data before creating E2 to Actual Event
	 * @return
	 */
	private boolean validateAddEditE2aEvent(){
		
		if(Utility.isStringNullOrEmpty(m_strE2aEventDesc)){
			addMessage(FacesMessage.SEVERITY_WARN, "Event Description must be entered.", null, MESSAGE_ID_CREATE_E2A_EVENT_DETAILS);
			RequestContext.getCurrentInstance().execute("document.getElementById('e2aEventCreationDetailsFormId:eventDesc').focus();");
			return false;
		}
		
		if(Utility.isStringNullOrEmpty(m_strSelectedNmEventName)){
			addMessage(FacesMessage.SEVERITY_WARN, "Please select a New Model Event", null, MESSAGE_ID_CREATE_E2A_EVENT_DETAILS);
			return false;
		}
		
		if(Utility.isStringNullOrEmpty(m_strSelectedActEventName)){
			addMessage(FacesMessage.SEVERITY_WARN, "Please select an Actual Event", null, MESSAGE_ID_CREATE_E2A_EVENT_DETAILS);
			return false;
		}
		
		return true;
	}
		
	private boolean validateAddEditEvent(){
		if(Utility.isStringNullOrEmpty(m_strEventDesc)){
			addMessage(FacesMessage.SEVERITY_WARN, "Event Description must be entered.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			setFieldFocus("eventCreationDetailsFormId:formFocusIDDynamic", "eventCreationDetailsFormId:eventDesc");
			return false;
		} else if(m_strEventType.equals("MPCE") && !m_bFreezed && Utility.isStringNullOrEmpty(m_strBeginDate)){//Project Id: PR03601 CART 2 Phase 2: validation added for Begin and End dates.
			addMessage(FacesMessage.SEVERITY_WARN, "Begin Date must be entered.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			setFieldFocus("eventCreationDetailsFormId:formFocusIDDynamic", "eventCreationDetailsFormId:beginDateId");
			return false;
		} else if(m_strEventType.equals("MPCE") && !m_bFreezed && Utility.isStringNullOrEmpty(m_strEndDate)){
			addMessage(FacesMessage.SEVERITY_WARN, "End Date must be entered.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			setFieldFocus("eventCreationDetailsFormId:formFocusIDDynamic", "eventCreationDetailsFormId:endDateId");
			return false;
		}
		
		
		if(!m_bLoaded){
			if(!m_strEventType.equals("BUCE")){
				if(Utility.isStringNullOrEmpty(m_strPartSource)){
					addMessage(FacesMessage.SEVERITY_WARN, "Part Source must be specified.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					m_strPartSource = "TS";
					RequestContext.getCurrentInstance().update("eventCreationDetailsFormId:eventDetailTabView:pSource");
					return false;
				}

				/**
				 * Project Id: PR03601 CART 2 Phase 2.
				 * Changes Done: Commenting the validations for Frame, Engine and Mission dates. 
				 * As the said dates are removed from Event Details screen. 
				 */

				
				if(null!=m_strPartSource && m_strPartSource.equals("PC") && null!=m_lSelectedPartEventList && m_lSelectedPartEventList.size()>1){
					addMessage(FacesMessage.SEVERITY_WARN, "Can only specify one Part Source Event for copy as is", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					return false;
				}
				if(m_bolIsIPSUser){
					if(m_strAvailableMonthlyEventsForIPS==null){
						addMessage(FacesMessage.SEVERITY_WARN, "Part Source Actual Event must be selected.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						return false;
					}
					if(m_hmpAvailableIPSEventsForIPS!=null && m_hmpAvailableIPSEventsForIPS.size()>1 && (m_strAvailableIPSEventsForIPS==null || m_strAvailableIPSEventsForIPS.isEmpty())){
						addMessage(FacesMessage.SEVERITY_WARN, "Part Source IPS Event must be selected.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						return false;
					}
				}
			}else{
				if(Utility.isStringNullOrEmpty(m_strAvailableActualEvents)){
					if(!m_bolIsIPSUser)
					{	
						addMessage(FacesMessage.SEVERITY_WARN, "Please select a Previous Balanced Month Event", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						return false;
					}
					else if(m_hmapAvailableActualEvents!=null && m_hmapAvailableActualEvents.size()>1)
					{	
						addMessage(FacesMessage.SEVERITY_WARN, "Please select a Previous IPS Actual Event", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						return false;
					}

				}
				/**
				 * Project Id: PR03601 CART 2 Phase 3.
				 * Changes Done: validation added for Available IPS Budget event of IPS Event Creation
				 * Added below IF clause 
				 */
				//chk it is Mandatory or not?
				
				if(Utility.isDateEmpty(m_dateCostEffDate,"MM/dd/yyyy")){
					addMessage(FacesMessage.SEVERITY_WARN, "Cost Effective Date must be entered", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					return false;
				}
				if(Utility.isDateEmpty(m_dateBudgetEffDate,"MM/dd/yyyy")){
					addMessage(FacesMessage.SEVERITY_WARN, "Budget Effective Date must be entered", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					return false;
				}
				if(null==m_nBudgetMonth){
					addMessage(FacesMessage.SEVERITY_WARN, "Budget Months must be entered", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					return false;
				}else if(!Utility.isNumber(String.valueOf(m_nBudgetMonth)) || m_nBudgetMonth > 15){        // change according cart2 phase2 sprint1 defect820
					addMessage(FacesMessage.SEVERITY_WARN, "Budget Months is invalid", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
					return false;
				}
				if(Utility.isStringNullOrEmpty(m_strAvailableBudgetEvents)){
					if(m_bolIsIPSUser)
					{
						addMessage(FacesMessage.SEVERITY_WARN, "Please select a Available MPC Budget Event", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						return false;
					}
					//CART 100KI START
					else if(m_strEventName.length()>=7)
					{
						//Testing for PSP - Revert the condition for PSP for CPT-2003 which was added in CPT-2002
						//if(!m_strEventName.trim().contains("PSP")){
							if(m_strEventName.length()>10)
							{
								if (!(m_strEventName.substring(5,8).equals("BUD") || m_strEventName.substring(5,8).equals("CST")))
								{
									addMessage(FacesMessage.SEVERITY_WARN, "Please select the Previous Balanced Budget Event", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
									return false;
								}
							}
							else if(m_strEventName.length()==10)
							{
								if(	!(m_strEventName.substring(4,7).equals("BUD") || m_strEventName.substring(4,7).equals("CST")))
								{
									addMessage(FacesMessage.SEVERITY_WARN, "Please select the Previous Balanced Budget Event", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
									return false;
								}
							}

						}//}
					//CART 100KI END
				}
				if(Utility.isStringNullOrEmpty(m_strAvailableIPSBudgetEvents)){
					if(m_hmapAvailableIPSBudgetEvents!=null && m_hmapAvailableIPSBudgetEvents.size()>1)
					{	
						addMessage(FacesMessage.SEVERITY_WARN, "Please select a Previous IPS Budget Event", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
						return false;
					}

				}
			}
		}
			return true;
	}
	public void generateColor(){
		logger.debug("\n Entering method - init() in EnterBillBackCostBean");
		if(!Utility.isStringNullOrEmpty(m_strPlantTarget) && !Utility.isStringNullOrEmpty(m_strReqAppModel)){
		ResponseDVO responseDVO = null;
		RequestDVO requestDVO =  new RequestDVO();
		String strQuery = EventCreationSQLIF.MTC_COLOR_LIST_DD;
		List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
		AbstractDVO abstractDVO = new AbstractDVO();
		//Dropdown object for event stage code
		DropdownDVO obj = null;
		Object[] queryObject = null;
		List<Object> queryList = new ArrayList<Object>();
		queryList.add(m_strPlantTarget);
		queryList.add(m_strReqAppModel);
		if(Utility.isStringNullOrEmpty(m_strType)){
			strQuery = strQuery.replace("--##MTC_TYPE##--", "MTC_TYPE");
		}else{
			queryList.add(m_strType);
			strQuery = strQuery.replace("--##MTC_TYPE##--", "?");
		}
		
		if(Utility.isStringNullOrEmpty(m_strOption)){
			strQuery = strQuery.replace("--##MTC_OPTION##--", "MTC_OPTION");
		}else{
			queryList.add(m_strOption);
			strQuery = strQuery.replace("--##MTC_OPTION##--", "?");
		}
		queryObject = queryList.toArray();
		
		  obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.COLOR_DROPDOWN,
				  strQuery,
				  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,
				  ApplicationConstantsIF.APP_CONSTANTS.CODE_COLUMN,queryObject);
				  
				  inList.add(obj);
		  
		  
			abstractDVO.setObject(inList);
			requestDVO.setM_abstractDVO(abstractDVO);
			
		  
		

		try {
			responseDVO = eventCreationService.populateDropdown(requestDVO);
		} catch (ApplicationException e) {
			handleApplicationException(e);
		}
		LinkedHashMap<String,LinkedHashMap<Object,Object>> outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
		m_hmpColor = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.COLOR_DROPDOWN);
		}
		logger.debug("\n Entering method - init() in EnterBillBackCostBean");
	}
	
	public void onPageload(){
		if(m_bResetSearchFieldParams){
			clearManagedBeansFromSession("");
		}
	}
	public void handleEventTypeChange(){
		m_bResetSearchFieldParams = false;
		m_bCreateEventTypeMsgFlag = true;
		m_strMassProdYear = null;
		m_strMassProdMonth = null;
		m_strMassProdCustomID = null;
		m_strMassProdCIPSCompany=null;
		if(null!=m_strPartSource && m_strPartSource.equals("PC") && null!=m_lSelectedPartEventList && m_lSelectedPartEventList.size()>1){
			addMessage(FacesMessage.SEVERITY_WARN, "Can only specify one Part Source Event for copy as is", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
		
		/**
		 * Project Id: PR03601 CART 2 Phase 2.
		 * Changes Done: Custom Id changed from text box to drop down. Populating drop down based on the logged in user.
		 * For Admin - ACT and PSP Admin - PSP 
		 */
		try{
			if(StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.ADMINISTRATOR.value)){
				m_hmpMassProdCustomId = new HashMap<String, String>();
				//m_hmpMassProdCustomId.put("", "");
				m_hmpMassProdCustomId.put(ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPACTUAL.value, ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPACTUAL.value);
			} else if(StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.PSPADMINISTRATOR.value)){
				m_hmpMassProdCustomId = new HashMap<String, String>();
				//m_hmpMassProdCustomId.put("", "");
				m_hmpMassProdCustomId.put(ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPPSP.value, ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPPSP.value);
			} else if(StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.MEX_ADMIN.value)){
				m_hmpMassProdCustomId = new HashMap<String, String>();
				//m_hmpMassProdCustomId.put("", "");
				m_hmpMassProdCustomId.put(ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPMEX.value, ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPMEX.value);
			}
			else if(StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HAM_Administrator.value)||
					StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HCM_Administrator.value)||
					StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HDM_Administrator.value)||
					StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMA_Administrator.value)||
					StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMIN_Administrator.value)){
				m_hmpMassProdCustomId = new HashMap<String, String>();
				//m_hmpMassProdCustomId.put("", "");
				m_hmpMassProdCustomId.put(ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPIPS.value, ApplicationConstantsIF.APP_CONSTANTS.EVENT_TYPES.MPIPS.value);
				m_hmpMassProdIPSCompany=new HashMap<String, String>();
				if(StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HAM_Administrator.value))
					m_hmpMassProdIPSCompany.put("HAM", "HAM");
				else if(StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HCM_Administrator.value))
					m_hmpMassProdIPSCompany.put("HCM", "HCM");
				else if(StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HDM_Administrator.value))
					m_hmpMassProdIPSCompany.put("HDM", "HDM");
				else if(StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMA_Administrator.value))
					m_hmpMassProdIPSCompany.put("HMA", "HMA");
				else if(StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMIN_Administrator.value))
					m_hmpMassProdIPSCompany.put("HMIN", "HMIN");
				
			}
		}catch (Exception exception){
			handleSystemException(exception, "createEventFormId:messages");
		}
		
		RequestContext.getCurrentInstance().update("selectEventTypeMsgPG");
		clearCreateEventVariables();
	}
	public void handleEventPartSourceTypeChange(){
		if(null!=m_strPartSource && m_strPartSource.equals("PC") && null!=m_lSelectedPartEventList && m_lSelectedPartEventList.size()>1){
			addMessage(FacesMessage.SEVERITY_WARN, "Can only specify one Part Source Event for copy as is", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
		}
	}
	
	
	private boolean validateEventCreation(){
		if(Utility.isStringNullOrEmpty(m_strCreateEventType)){
			addMessage(FacesMessage.SEVERITY_WARN, "An event type must be selected", null, MESSAGE_ID_CREATE_EVENT);
			return false;
		}
		if("MPCE".equals(m_strCreateEventType)){
			if(Utility.isStringNullOrEmpty(m_strMassProdYear)){
				addMessage(FacesMessage.SEVERITY_WARN, "Mass Production Year must be entered for Mass Production Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}else{
				if(!Utility.testRegex(m_strMassProdYear, "^[0-9]{4}$") || Integer.parseInt(m_strMassProdYear) < 1900){
					addMessage(FacesMessage.SEVERITY_WARN, "The Year entered is invalid", null, MESSAGE_ID_CREATE_EVENT);
					return false;
				}
			}
			if(Utility.isStringNullOrEmpty(m_strMassProdMonth)){
				addMessage(FacesMessage.SEVERITY_WARN, "Mass Production Month must be entered for Mass Production Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}else{
				if(Utility.isNumber(m_strMassProdMonth)){
					if(!(Integer.parseInt(m_strMassProdMonth)>=1 && Integer.parseInt(m_strMassProdMonth)<=12 )){
						addMessage(FacesMessage.SEVERITY_WARN, "The Month entered is invalid. Month must be in the range of 1-12", null, MESSAGE_ID_CREATE_EVENT);
						return false;
					}
				}else{
					addMessage(FacesMessage.SEVERITY_WARN, "The Month entered is invalid. Month must be in the range of 1-12", null, MESSAGE_ID_CREATE_EVENT);
					return false;
				}
			}
			if(null==m_strMassProdCustomID || m_strMassProdCustomID.isEmpty()){
				addMessage(FacesMessage.SEVERITY_WARN, "Mass Production Custom ID must be entered for Mass Production Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}
			if((StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HAM_Administrator.value)||
					StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HCM_Administrator.value)||
					StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HDM_Administrator.value)||
					StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMA_Administrator.value)||
					StringUtils.equalsIgnoreCase(getM_userInfoDVO().getM_strCurrentRole(), ApplicationConstantsIF.USER_APP_CONSTANTS.USER_ROLES.IPS_HMIN_Administrator.value))
					&&(m_strMassProdCIPSCompany==null||m_strMassProdCIPSCompany.isEmpty())){
				addMessage(FacesMessage.SEVERITY_WARN, "Mass Production Company must be entered for Mass Production Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}
		}else if("NMCE".equals(m_strCreateEventType)){
			
			if(Utility.isStringNullOrEmpty(m_strEventName)){
				addMessage(FacesMessage.SEVERITY_WARN, "Event Name must be entered", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}			
		}else if("BUCE".equals(m_strCreateEventType)){
			
			if(Utility.isStringNullOrEmpty(m_strKIYear)){
				addMessage(FacesMessage.SEVERITY_WARN, "KI Information must be entered for Budget Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}else{
				//CART 100KI START
				if(m_strKIYear.length()>5){
					addMessage(FacesMessage.SEVERITY_WARN, "Ki Information should not be more than 5 characters", null, MESSAGE_ID_CREATE_EVENT);
					return false;
				}
				//CART 100KI END
				if(m_strKIYear.length()<4){
					addMessage(FacesMessage.SEVERITY_WARN, "KI Information should not be less than 4 characters", null, MESSAGE_ID_CREATE_EVENT);
					return false;
				}
			}
			
			if(Utility.isStringNullOrEmpty(m_strBudgetEventTiming)){
				addMessage(FacesMessage.SEVERITY_WARN, "Please select the Event Timing", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}
			
			if(Utility.isStringNullOrEmpty(m_strIPSCompany) && m_bolIsIPSUser){
				addMessage(FacesMessage.SEVERITY_WARN, "Please select the IPS Company", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}
			
			if(Utility.isStringNullOrEmpty(m_strVehicleType)&&m_bolIsIPSUser){
				addMessage(FacesMessage.SEVERITY_WARN, "Custom ID must be entered for Budget IPS Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}else if(Utility.isStringNullOrEmpty(m_strVehicleType)){
				addMessage(FacesMessage.SEVERITY_WARN, "Auto/PSP type must be specified", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}
		} 
		/**
		 * Project Id: PR03601 CART 2 Phase 2.
		 * Added new Event Type: E2 To Actual event
		 */
		else if("E2CE".equals(m_strCreateEventType)){
			if(Utility.isStringNullOrEmpty(m_strE2aYear)){
				addMessage(FacesMessage.SEVERITY_WARN, "Year must be entered for E2 To Actual Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}else{
				if(!Utility.testRegex(m_strE2aYear, "^[0-9]{4}$") || Integer.parseInt(m_strE2aYear) < 1900){
					addMessage(FacesMessage.SEVERITY_WARN, "The Year entered is invalid", null, MESSAGE_ID_CREATE_EVENT);
					return false;
				}
			}
			
			if(Utility.isStringNullOrEmpty(m_strE2aCustomID)){
				addMessage(FacesMessage.SEVERITY_WARN, "Custom ID must be entered for E2 To Actual Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}
		}
		
		else if("BIM".equals(m_strCreateEventType)){
			
			if(Utility.isStringNullOrEmpty(m_strBIMEventVersion)){
				addMessage(FacesMessage.SEVERITY_WARN, "Version must be entered for BIM Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}
			if(Utility.isStringNullOrEmpty(m_strBIMCustomID)){
				addMessage(FacesMessage.SEVERITY_WARN, "Custom id must be entered for BIM Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}
			if(Utility.isStringNullOrEmpty(m_strBIMKiYear)){
				addMessage(FacesMessage.SEVERITY_WARN, "Ki year must be entered for BIM Events", null, MESSAGE_ID_CREATE_EVENT);
				return false;
			}
			try {
				boolean eventBIMNameExist = eventCreationService.validateBIMEventName(m_strEventNameCreate);
				if(!eventBIMNameExist){
					addMessage(FacesMessage.SEVERITY_WARN, "BIM Event with same name already exists", null, MESSAGE_ID_CREATE_EVENT);
					return false;
				}
			} catch (ApplicationException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return true;
	}
	
	/* Project Id:- PR03601
	 * Changes Done: This method is called when user selects "No" option in event creation
	 */
	
	public String noClicked(){
		m_bIsCreateModify=true;
		
		FacesContext facesContext = FacesContext.getCurrentInstance();
		SearchEventBackingBean searchEventBackingBean
		    = (SearchEventBackingBean) facesContext.getApplication()
		    .getVariableResolver().resolveVariable(facesContext, "searchEventBackingBean");
		return  searchEventBackingBean.noClicked(m_strEventNameCreate,m_strCreateEventType);
		
	}
	
	public void onDoubleClickAddEventSec(SelectEvent event){
		onDataEntryTransfer("Add");
	}
	public void onDoubleClickremoveEventSec(SelectEvent event){
		onDataEntryTransfer("Remove");
	}
	public void onDoubleClickAddPartSource(SelectEvent event){
		addPartSource();
	}
	public void onDoubleClickRemovePartSource(SelectEvent event){
		deletePartSource();
	}
	public void onDoubleClickAddCostSource(SelectEvent event){
		addCostSource();
	}
	public void onDoubleClickRemoveCostSource(SelectEvent event){
		deleteCostSource();
	}
	public void onDoubleClickAddInvestmentSource(SelectEvent event){
		addInvestmentSource();
	}
	public void onDoubleClickRemoveInvestmentSource(SelectEvent event){
		deleteInvestmentSource();
	}
	public void onDoubleClickCostChangeReason(SelectEvent event){
		loadCostChangeReasonDlg("Details");
	}
	public void onDoubleClickExchangeRateReason(SelectEvent event){
		showAddUpdateDialog("Detail");
	}
	public void onDoubleClickAddCostSourceNewModel(SelectEvent event){
		addCostSourceNewModel();
	}
	public void onDoubleClickRemoveCostSourceNewModel(SelectEvent event){
		deleteCostSourceNewModel();
	}
	
	public void sortListener(String sortedList){
	if(null != sortedList){
		if(sortedList.equalsIgnoreCase("PART_SOURCE")){
			if(null != m_lAvailablePartEventList && !m_lAvailablePartEventList.isEmpty()){
				m_SAvailablePartEventSourceDVO = m_lAvailablePartEventList.get(0);
			}
		}  else if(sortedList.equalsIgnoreCase("PART_SOURCE_SELECTED")){
			if(null != m_lSelectedPartEventList && !m_lSelectedPartEventList.isEmpty()){
				m_SelectedPartEventSourceDVO = m_lSelectedPartEventList.get(0);
			}
		} else if(sortedList.equalsIgnoreCase("COST_SOURCE")){
			if(null != m_lAvailableCostEventList && !m_lAvailableCostEventList.isEmpty()){
				m_SAvailableCostEventSourceDVO = m_lAvailableCostEventList.get(0);
			}
		}  else if(sortedList.equalsIgnoreCase("COST_SOURCE_SELECTED")){
			if(null != m_lSelectedCostEventList && !m_lSelectedCostEventList.isEmpty()){
				m_SelectedCostEventSourceDVO = m_lSelectedCostEventList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("INVESTMENT_SOURCE")){
			if(null != m_lAvailableInvestmentEventList && !m_lAvailableInvestmentEventList.isEmpty()){
				m_SAvailableInvestmentEventSourceDVO = m_lAvailableInvestmentEventList.get(0);
			}
		}  else if(sortedList.equalsIgnoreCase("INVESTMENT_SOURCE_SELECTED")){
			if(null != m_lSelectedInvestmentEventList && !m_lSelectedInvestmentEventList.isEmpty()){
				m_SelectedInvestmentEventSourceDVO = m_lSelectedInvestmentEventList.get(0);
			}
		} else if(sortedList.equalsIgnoreCase("EVENT_STATUS")){
			if(null != m_lEventStatuslList && !m_lEventStatuslList.isEmpty()){
				m_EventStatusDVO = m_lEventStatuslList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("COST_CHANGE_REASON")){		
			if(null!=m_lCostChangeReasonlList && m_lCostChangeReasonlList.size()>0){
				m_CostChangeReasonSelectedDVO = m_lCostChangeReasonlList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("DELETE_COST_CHANGES")){
			if(null!=m_lCostBegEffDateList && m_lCostBegEffDateList.size()>0){
				m_CostBegEffDateSelectedDVO = m_lCostBegEffDateList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("REQUESTED_APPLICATIONS")){
			if(null!=m_lRequestedApplList && m_lRequestedApplList.size()>0){
				m_RequestedApplDetailsDVO = m_lRequestedApplList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("DATA_ENTRY_UNFROZEN")){
			if(m_lDataEntryUnFrozenList != null && m_lDataEntryUnFrozenList.size() != 0){
				addDataEntry = (KeyValuePairDVO)m_lDataEntryUnFrozenList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("DATA_ENTRY_FROZEN")){
			if(m_lDataEntryFrozenList != null && m_lDataEntryFrozenList.size() != 0){
				removeDataEntry = (KeyValuePairDVO)m_lDataEntryFrozenList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("EXCHANGE_RATE")){
			if(m_arlExcRateList != null && m_arlExcRateList.size() != 0){
				m_selectedExchngRate = (ExchangeRateDVO)m_arlExcRateList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("FRAME_ENGINE_MISSION")){
			if(m_arlFEMList != null && m_arlFEMList.size() != 0){
				m_selectedFEMLink = m_arlFEMList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("AVAILABLE_APPLICATIONS")){
			/*Fix for Filter and Sort Issue*/
			DataTable dataTable = (DataTable) FacesContext.getCurrentInstance().getViewRoot().findComponent("reqAppFormId:selectedApps");
			if(null != dataTable && dataTable.getFilters().isEmpty()){//only if filter is not present then need to reset the data table as filter is not present still filter is applied and no records are displayed. (Filter and sort issue of JSF)
				dataTable.reset();
				dataTable.setValueExpression("sortBy", sortColumnValue);
				dataTable.setSortOrder(sortOrderValue);
			}
		}else if(sortedList.equalsIgnoreCase("SELECTED_APPLICATIONS")){
			/*Fix for Filter and Sort Issue*/
			DataTable dataTable = (DataTable) FacesContext.getCurrentInstance().getViewRoot().findComponent("reqAppFormId:selectedeventsAvailableApps");
			if(null != dataTable && dataTable.getFilters().isEmpty()){//only if filter is not present then need to reset the data table as filter is not present still filter is applied and no records are displayed. (Filter and sort issue of JSF)
				dataTable.reset();
				dataTable.setValueExpression("sortBy", sortColumnValue);
				dataTable.setSortOrder(sortOrderValue);
			}
		} else if(sortedList.equalsIgnoreCase("COST_SOURCE_NEW_MODEL")){
			if(null != m_lAvailableCostSourceNewModelEventList && !m_lAvailableCostSourceNewModelEventList.isEmpty()){
				m_SCostNewModelEventSourceDVO = m_lAvailableCostSourceNewModelEventList.get(0);
			}
		} else if(sortedList.equalsIgnoreCase("COST_SOURCE_SELECTED_NEW_MODEL")){
			if(null != m_lSelectedCostSourceNewModelEventList && !m_lSelectedCostSourceNewModelEventList.isEmpty()){
				m_SelectedCostNewModelEventSourceDVO = m_lSelectedCostSourceNewModelEventList.get(0);
			}
		}else if(sortedList.equals("NEW_MODEL_EVENTS")){
			if(m_newModelEventList != null && m_newModelEventList.size() != 0){
				m_selectedNewModelEvent = (EventDVO) m_newModelEventList.get(0);
			}
		}else if(sortedList.equals("ACTUAL_EVENTS")){
			if(m_actualEventList != null && m_actualEventList.size() != 0){
				m_selectedActualEvent = (EventDVO) m_actualEventList.get(0);
			}
		}else if(sortedList.equalsIgnoreCase("AVAILABLE_PROD_VOL_APPLICATIONS")){//in case required in future as for now it has multiple selection.
			/*Fix for Filter and Sort Issue*/
			DataTable dataTable = (DataTable) FacesContext.getCurrentInstance().getViewRoot().findComponent("reqAppFormId:prodVolApps");
			if(null != dataTable && dataTable.getFilters().isEmpty()){//only if filter is not present then need to reset the data table as filter is not present still filter is applied and no records are displayed. (Filter and sort issue of JSF)
				dataTable.reset();
				dataTable.setValueExpression("sortBy", sortColumnValue);
				dataTable.setSortOrder(sortOrderValue);
			}
		}else if(sortedList.equalsIgnoreCase("DUPLICATE_MTO_APPLICATIONS")){//in case required in future as it has multiple selection.
			if(m_lAvailableProdVolRequestedApplList != null && m_lAvailableProdVolRequestedApplList.size() != 0){
			}
		}
	}
}
	

	public void addNewInDialog(){
		if(!m_bCostChangeAddFlag){
			m_strPriority = null;
			m_strCostChangeCode = null;
			m_bCostChangeAddFlag = true;
		}
		else{	
			
			try {
				if(validateCostChangeReason()){
					m_strCostChangeReasonFlag = ApplicationConstantsIF.APP_CONSTANTS.ADD_FLAG;
					modifyCostChangeReason();
					m_strPriority = null;
					m_strCostChangeCode = null;
					m_bCostChangeAddFlag = true;
				}
			} catch (ApplicationException e) {
					handleApplicationException(e,MESSAGE_ID_COST_CHANGE_REASON_FORM);
				}catch (Exception ex) {
					handleSystemException(ex,MESSAGE_ID_COST_CHANGE_REASON_FORM);
				}
			}
			
		}
	/**
	 * This method redirects the user to the Index / Search screen
	 * @return
	 */
	public String cancelToIndex() {
		if(m_bAddClickedFromSearchScreen){
		FacesContext facesContext = FacesContext.getCurrentInstance();
		SearchEventBackingBean searchEventBackingBean = (SearchEventBackingBean) facesContext.getApplication()
		    .getVariableResolver().resolveVariable(facesContext, "searchEventBackingBean");
		
		EventDVO eventDVO = eventSearchDVO;
		
		return searchEventBackingBean.returnToSearchScreen(eventDVO);
		}else{
			return "index?faces-redirect=true";
		}
		
	}
	
	/* Project Id:- PR03601
	 * Changes Done: Function to get list for "View Copy BOM List" 
	 */
	
	public void viewCopyBOMList() {
		logger.debug("\n Entering viewBOMList() "); 
		
		//Code for View Copy BOM List
		try {
			if(m_lSelectedPartEventList!=null && !m_lSelectedPartEventList.isEmpty()){
				int flag=0;
	
				RequestDVO requestDVO = new RequestDVO();
				ResponseDVO responseDVO = null;
				m_lViewCopyBOMList=new ArrayList<RequestedApplicationDVO>();
				
				StringBuffer m_strMonthList = new StringBuffer();
				m_strMonthList = getPreviousMonthsViewCopyBOMList();
				AbstractDVO abstractDVO = new AbstractDVO();
				abstractDVO.setObject(prepareRequestDVOForProdVol());
				requestDVO.setM_abstractDVO(abstractDVO);
				    responseDVO=eventCreationService.viewCopyBOMList(requestDVO);
					if(responseDVO!=null){
						m_lViewCopyBOMList.clear();
						m_lViewCopyBOMList=(ArrayList)((HashMapDVO)responseDVO.getM_abstractDVO()).getM_hmpMap().get("BOMList");
		
		
						if(null!=m_lViewCopyBOMList && m_lViewCopyBOMList.size()>0)
							m_ViewBomListDVO = m_lViewCopyBOMList.get(0);
					}
				
				resetDataGrid("viewCopyBOMListForm:BOMListTable");//resetting the grid in order to remove filters applied
				RequestContext.getCurrentInstance().execute("PF('BOMListTable').clearFilters()");
				RequestContext context = RequestContext.getCurrentInstance();
				context.update("viewCopyBOMList");
				context.execute("PF('viewCopyBOMList').show();");
			} else {
				addMessage(FacesMessage.SEVERITY_WARN, "Please select prior event in Part Source tab on Event Details screen.", null, MESSAGE_ID_REQUESTED_APPLICATION);
			}
			
		} catch (ApplicationException e) {
			handleApplicationException(e,MESSAGE_ID_REQUESTED_APPLICATION);
		}catch (Exception ex) {
			handleSystemException(ex,MESSAGE_ID_REQUESTED_APPLICATION);
		}
	
		logger.debug("\n Exiting viewBOMList() "); 
	}
	
	private StringBuffer  getPreviousMonthsList(){
		ArrayList<BigDecimal> monthList=new ArrayList<BigDecimal>();
		for(int i=4;i<=12;i++){
			monthList.add(new BigDecimal(i));
		}
		monthList.add(new BigDecimal(1));
		monthList.add(new BigDecimal(2));
		monthList.add(new BigDecimal(3));

		int index=monthList.indexOf(new BigDecimal(getM_strEventName().substring(4, 6)));
		monthList.subList(index, monthList.size()).clear();

		StringBuffer m_strMonthList = new StringBuffer();  
		m_strMonthList.append("");
		for(int i = 0; i < monthList.size(); i++) {
			if(i == 0) {
				m_strMonthList.append("'"+monthList.get(i)+"'");
			} else {
				m_strMonthList.append(" ,'"+monthList.get(i)+"' ");
			}
		}
		return m_strMonthList;
	}
	
	private StringBuffer  getPreviousMonthsViewCopyBOMList(){
		ArrayList<BigDecimal> monthList=new ArrayList<BigDecimal>();
		for(int i=4;i<=12;i++){
			monthList.add(new BigDecimal(i));
		}
		monthList.add(new BigDecimal(1));
		monthList.add(new BigDecimal(2));
		monthList.add(new BigDecimal(3));

		int index=monthList.indexOf(new BigDecimal(getM_strEventName().substring(4, 6)));
		if(index!=0)
			monthList.subList(index, monthList.size()).clear();
		else
			monthList.clear();

		StringBuffer m_strMonthList = new StringBuffer();  
		m_strMonthList.append("");
		for(int i = 0; i < monthList.size(); i++) {
			if(i == 0) {
				m_strMonthList.append("'"+monthList.get(i)+"'");
			} else {
				m_strMonthList.append(" ,'"+monthList.get(i)+"' ");
			}
		}
		return m_strMonthList;
	}
	
	private StringBuffer  getFutureMonthsList(){
		ArrayList<BigDecimal> monthList=new ArrayList<BigDecimal>();
		for(int i=4;i<=12;i++){
			monthList.add(new BigDecimal(i));
		}
		monthList.add(new BigDecimal(1));
		monthList.add(new BigDecimal(2));
		monthList.add(new BigDecimal(3));

		int index=monthList.indexOf(new BigDecimal(getM_strEventName().substring(4, 6)));
		monthList.subList(0, index).clear();

		StringBuffer m_strMonthList = new StringBuffer();  
		m_strMonthList.append("");
		if(null!=monthList && !monthList.isEmpty()){
			for(int i = 0; i < 2; i++) {//Changed to 2 as only current and 1 future month is required.
				if(i == 0) {
					m_strMonthList.append("'"+monthList.get(i)+"'");
				} else if(monthList.size()>1) {
					m_strMonthList.append(" ,'"+monthList.get(i)+"' ");
				}
			}
		}
		
		return m_strMonthList;
	}
	
	private StringBuffer  getBudgetFutureMonthsList(){
		ArrayList<BigDecimal> monthList=new ArrayList<BigDecimal>();
		for(int i=4;i<=12;i++){
			monthList.add(new BigDecimal(i));
		}
		monthList.add(new BigDecimal(1));
		monthList.add(new BigDecimal(2));
		monthList.add(new BigDecimal(3));

		int index=monthList.indexOf(new BigDecimal(getM_strEventName().substring(4, 6)));
		monthList.subList(0, index).clear();

		StringBuffer m_strMonthList = new StringBuffer();  
		m_strMonthList.append("");
		if(null!=monthList && !monthList.isEmpty()){
			for(int i = 0; i < monthList.size(); i++) {
				if(i>1){//Excluding the current and current+1 month 
					if(i == 2) {
						m_strMonthList.append("'"+monthList.get(i)+"'");
					} else if(monthList.size()>1) {
						m_strMonthList.append(" ,'"+monthList.get(i)+"' ");
					}
				}
				
			}
		}
		
		return m_strMonthList;
	}
	
	public void onSortingBOMList(String sortedList){
		if(sortedList.equalsIgnoreCase("BOM_LIST") && 
				(m_lViewCopyBOMList != null && m_lViewCopyBOMList.size() > 0)){
			m_ViewBomListDVO=m_lViewCopyBOMList.get(0);
		}
	}
	
	/**
	 * This method validates before saving requested application. (On click of OK and Apply on Requested Application screen)
	 * 1. Checks whether Applications match based on the Target model Code and display in case match, 
	 * 	  then allow user remove and keep as is and continue with saving.
	 */
	public void validateOkApplyRequestedApplication(String btnClicked){
		logger.debug("\n Entering method - validateOkApplyRequestedApplication() in CreateEventBackingBean");
		
		m_lDuplicateMTOApplList = new ArrayList<RequestedApplicationDVO>();
		if(null!=m_lDuplicateMTOApplFinalToDeleteDVOList)
			m_lDuplicateMTOApplFinalToDeleteDVOList.clear();
		try{
			//Logic to check duplicate MTOs based on Target Model Dev Code(first 3 characters matching and last character should be different).
			//warning: In case logic changed here need to apply same logic in displayConfirmDialogEvent()
			if(null!=m_lAvailableRequestedApplFinalList && !m_lAvailableRequestedApplFinalList.isEmpty()){
				
				for(RequestedApplicationDVO duplicateCheck : m_lAvailableRequestedApplFinalList){
					for(RequestedApplicationDVO checkIn : m_lAvailableRequestedApplFinalList){
						if(!(duplicateCheck.equals(checkIn)) && duplicateCheck.getM_strModel()!=null && checkIn.getM_strModel()!=null &&
								StringUtils.equals(duplicateCheck.getM_strModel().substring(0, 3),checkIn.getM_strModel().substring(0, 3)) &&
								!StringUtils.equals(duplicateCheck.getM_strModel().substring(3, 4),checkIn.getM_strModel().substring(3, 4)) 
								
								){
							m_lDuplicateMTOApplList.add(duplicateCheck);
							break;//as in case there more than 2 such record the list would have duplicate by adding toRemove again.
						}
					}
				}
			}
			//if duplicates open up the dialog
			if(null!=m_lDuplicateMTOApplList && !m_lDuplicateMTOApplList.isEmpty()){
				Collections.sort(m_lDuplicateMTOApplList, RequestedApplicationDVO.COMPARE_BY_MODEL);
				RequestContext.getCurrentInstance().update("viewDuplicateMTOListForm:viewDuplicateMTOListTable");
				RequestContext.getCurrentInstance().execute("PF('viewDuplicateMTOListDlg').show();");
				resetDataGrid("viewDuplicateMTOListForm:viewDuplicateMTOListTable");
				RequestContext.getCurrentInstance().update("viewDuplicateMTOListForm:duplicateReqApplMessages");//clear message in case present.
			} else{//else show confirmation dialog
				RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyReqAppl').show();");
			}
			setM_strRequestedApplOkApplyClicked(btnClicked);
		} catch (Exception exception){
			handleSystemException(exception, "viewDuplicateMTOListForm:duplicateReqApplMessages");
		}
		logger.debug("\n Exiting method - validateOkApplyRequestedApplication() in CreateEventBackingBean");
	}
	
	/**
	 * This method is called in click of cancel button on the View Duplicate MTO dialog, validate if user have deleted records and accordingly 
	 * display confirmation dialog or continue with cancel.  
	 */
	public void validateCancelDuplicateRequestedApplication(){
		if(null!=m_lDuplicateMTOApplFinalToDeleteDVOList && m_lDuplicateMTOApplFinalToDeleteDVOList.size()>0)
			RequestContext.getCurrentInstance().execute("PF('confirmDialogCancelDuplicateMTOs').show();");
		else
			RequestContext.getCurrentInstance().execute("PF('viewDuplicateMTOListDlg').hide();");
	}
	
	/**
	 * This method is called on click of yes button from the confirmation dialog on cancel button on the View Duplicate MTO dialog, no changes are saved and dialog is closed.
	 */
	public void cancelDuplicateRequestedApplication(){
		logger.debug("\n Entering method - cancelDuplicateRequestedApplication() in CreateEventBackingBean");
		
		//on click of cancel reset all the lists and close the popup do not save.
		if(null!=m_lDuplicateMTOApplList)
			m_lDuplicateMTOApplList.clear();
		if(null!=m_lDuplicateMTOApplToRemoveSelectedDVOList)
			m_lDuplicateMTOApplToRemoveSelectedDVOList.clear();
		if(null!=m_lDuplicateMTOApplFinalToDeleteDVOList)
			m_lDuplicateMTOApplFinalToDeleteDVOList.clear();
		if(null!=m_lDuplicateMTOApplListFltr)
			m_lDuplicateMTOApplListFltr.clear();
		setM_strRequestedApplOkApplyClicked("");
		RequestContext.getCurrentInstance().execute("PF('viewDuplicateMTOListDlg').hide();");
		logger.debug("\n Exiting method - cancelDuplicateRequestedApplication() in CreateEventBackingBean");
	}
	
	/**
	 * This method removes the MTOs selected on the View Duplicate MTO dialog on click of remove btn.(from the list not DB)
	 */
	public void removeDuplicateRequestedApplication(){
		logger.debug("\n Entering method - removeDuplicateRequestedApplication() in CreateEventBackingBean");
		try{
			//Only removing from the list not from DB. Later after click of Ok btn the records shall be actually deleted from the DB.
			//Add the removed records in the final list to delete which shall be carried forward to delete the record from the DB.
			if(null!=m_lDuplicateMTOApplToRemoveSelectedDVOList && !m_lDuplicateMTOApplToRemoveSelectedDVOList.isEmpty()){
				if(null==m_lDuplicateMTOApplFinalToDeleteDVOList)
					m_lDuplicateMTOApplFinalToDeleteDVOList = new ArrayList<RequestedApplicationDVO>();
				m_lDuplicateMTOApplFinalToDeleteDVOList.addAll(m_lDuplicateMTOApplToRemoveSelectedDVOList);//adding to final list.
				m_lDuplicateMTOApplList.removeAll(m_lDuplicateMTOApplFinalToDeleteDVOList);//remove from the list displyed on the screen.
				m_lDuplicateMTOApplToRemoveSelectedDVOList = new ArrayList<RequestedApplicationDVO>();//remove all selected records.
				
				//This code block will be executed in case filter is applied while removing.
				if(m_lDuplicateMTOApplListFltr!=null && !m_lDuplicateMTOApplListFltr.isEmpty()){
					m_lDuplicateMTOApplListFltr.removeAll(m_lDuplicateMTOApplFinalToDeleteDVOList);
				}
				
				RequestContext.getCurrentInstance().update("viewDuplicateMTOListForm:viewDuplicateMTOListTable");
				addMessage(FacesMessage.SEVERITY_INFO, "Selected Application removed. Click on Ok to save the change Or Click on Cancel in order revert the change.", null, "viewDuplicateMTOListForm:duplicateReqApplMessages");
			} else{
				//Show message select to remove.
				addMessage(FacesMessage.SEVERITY_WARN, "Please select an Application to remove.", null, "viewDuplicateMTOListForm:duplicateReqApplMessages");
			}
		} catch (Exception exception){
			handleSystemException(exception, "viewDuplicateMTOListForm:duplicateReqApplMessages");
		}
		logger.debug("\n Exiting method - removeDuplicateRequestedApplication() in CreateEventBackingBean");
	}
	
	public void saveOkApplyRequestedApplication(){
		logger.debug("\n Entering method - saveOkApplyRequestedApplication() in CreateEventBackingBean");
		try{
			RequestDVO requestDVO;
			//if there were duplicate MTOs and were removed then delete the MTOs removed from the list in the database
				// depending on what was clicked on the Requested Application screen
				//OK- do just close the confirm dialog and close the screen and land on the Event details screen and update the requested application tab.
				//Apply- just close the confirm dialog and update the Selected MTO table with removed records.
			if(null!=m_lDuplicateMTOApplFinalToDeleteDVOList && !m_lDuplicateMTOApplFinalToDeleteDVOList.isEmpty()){
				
				requestDVO = instantiateRequestDVO();
				//call DAO to delete from DB
				ListDVO listDVO = new ListDVO();
				listDVO.setList(m_lDuplicateMTOApplFinalToDeleteDVOList);
				requestDVO.setM_userInfoDVO(getM_userInfoDVO());
				requestDVO.setM_abstractDVO(listDVO);
				eventCreationService.deleteSelectedApplications(requestDVO,m_bLoaded);
				
				//fetches the updated list of Selected requested application to be displayed in requested app tab.
				
				//if condition based on btn pressed
				if(getM_strRequestedApplOkApplyClicked().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.OK_ACTION)){
					RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyReqAppl').hide();");
					RequestContext.getCurrentInstance().execute("PF('viewDuplicateMTOListDlg').hide();");
					FacesContext.getCurrentInstance().getExternalContext().redirect("createEventDetails.xhtml");
					returnToReqApplicationTab();
				}else if(getM_strRequestedApplOkApplyClicked().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.APPLY_ACTION)){
					getSelectedRequestedApplicationDetails();
					setM_lAvailableRequestedApplFinalList(m_lRequestedApplList);
					RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyReqAppl').hide();");
					RequestContext.getCurrentInstance().execute("PF('viewDuplicateMTOListDlg').hide();");
					RequestContext.getCurrentInstance().update("reqAppFormId:selectedeventsAvailableApps");
					
				}
			}
			//else depending on what was clicked on the Requested Application screen 
			//OK- do just close the confirm dialog and close the screen and land on the Event details screen and update the requested application tab.
			//Apply- just close the confirm dialog.
			else{
				
				//fetches the updated list of Selected requested application to be displayed in requested app tab.
				
				//if condition based on btn pressed
				if(getM_strRequestedApplOkApplyClicked().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.OK_ACTION)){
					RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyReqAppl').hide();");
					RequestContext.getCurrentInstance().execute("PF('viewDuplicateMTOListDlg').hide();");
					FacesContext.getCurrentInstance().getExternalContext().redirect("createEventDetails.xhtml");
					returnToReqApplicationTab();
				}else if(getM_strRequestedApplOkApplyClicked().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.APPLY_ACTION)){
					
					getSelectedRequestedApplicationDetails();
					setM_lAvailableRequestedApplFinalList(m_lRequestedApplList);
					
					RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyReqAppl').hide();");
					RequestContext.getCurrentInstance().execute("PF('viewDuplicateMTOListDlg').hide();");
					RequestContext.getCurrentInstance().update("reqAppFormId:selectedeventsAvailableApps");
				}
			}
		} catch (ApplicationException applException) {
			if(getM_strRequestedApplOkApplyClicked().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.OK_ACTION)){
				RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyReqAppl').hide();");
			} else if(getM_strRequestedApplOkApplyClicked().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.APPLY_ACTION)){
				RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyReqAppl').hide();");
			}
			handleApplicationException(applException, "viewDuplicateMTOListForm:duplicateReqApplMessages");
		} catch (Exception exception){
			if(getM_strRequestedApplOkApplyClicked().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.OK_ACTION)){
				RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyReqAppl').hide();");
			} else if(getM_strRequestedApplOkApplyClicked().equalsIgnoreCase(ApplicationConstantsIF.APP_CONSTANTS.APPLY_ACTION)){
				RequestContext.getCurrentInstance().execute("PF('confirmDialogOkApplyReqAppl').hide();");
			}
			handleSystemException(exception, "viewDuplicateMTOListForm:duplicateReqApplMessages");
		} 
		logger.debug("\n Exiting method - saveOkApplyRequestedApplication() in CreateEventBackingBean");
	}
	
	private void sortSelectedListByRowColor(){
        Collections.sort(m_lAvailableProdVolRequestedApplList, new Comparator(){
            public int compare(Object o1, Object o2) {
                int nResult = 0;
                String crf1 = ((RequestedApplicationDVO)o1).getM_strIsVolAddedRemove();
                String crf2 = ((RequestedApplicationDVO)o2).getM_strIsVolAddedRemove();
                return (crf2==null?"":crf2).compareTo(crf1==null?"":crf1);
            }
        });
    } 
	
	/**
	 * Project Id: PR03601 CART 2 Phase 2.
	 * This method validates the input on click of Ok/Apply button on Application screen
	 * @return
	 */
	public boolean validateAddNewMto(){
		
		if(m_RequestedApplicationDVO != null){
			if(Utility.isStringNullOrEmpty(m_RequestedApplicationDVO.getM_strReqAppModel())){
				addMessage(FacesMessage.SEVERITY_WARN, "Model Code must be entered", null, MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
				return false;
			}
			
			if(Utility.isStringNullOrEmpty(m_RequestedApplicationDVO.getM_strType())){
				addMessage(FacesMessage.SEVERITY_WARN, "MTC Type must be entered", null, MESSAGE_ID_REQUESTED_APPLICATION_ADD_EDIT);
				return false;
			}
		}
		
		return true;
	}
	
	/**
	 * Method is used to populate Plant for IPS users
	 */
	private void populateEventsListForIPS() throws ApplicationException {

		ResponseDVO responseDVO = null;
		RequestDVO requestDVO =  new RequestDVO();
		List<DropdownDVO> inList = new ArrayList<DropdownDVO>();
		AbstractDVO abstractDVO = new AbstractDVO();
		//Dropdown object for event stage code
		DropdownDVO obj = null;
		UserInfoDVO userInfoDVO=getM_userInfoDVO();
		String role=userInfoDVO.getM_strCurrentRole();
		if(role.contains("IPS")){
			role=role.substring(3, 7).trim();
		}

		obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.AVAILABLE_MONTHLY_ACTUAL_EVENT_IPS,
				EventCreationSQLIF.AVAILABLE_MONTHLY_EVENTS_FOR_IPS,
				"EVENT_NAME_TIMESTAMP",
				"EVENT_NAME",null);

		inList.add(obj);
		obj = new DropdownDVO(ApplicationConstantsIF.APP_CONSTANTS.AVAILABLE_IPS_ACTUAL_EVENT_IPS,
				EventCreationSQLIF.AVAILABLE_IPS_EVENTS_FOR_IPS.replace("%ROLE%", "%"+role+"%"),
				"EVENT_NAME_TIMESTAMP",
				"EVENT_NAME",null);
		inList.add(obj);
		abstractDVO.setObject(inList);
		requestDVO.setM_abstractDVO(abstractDVO);

		responseDVO = eventCreationService.populateDropdown(requestDVO);

		LinkedHashMap<String,LinkedHashMap<Object,Object>> outMap = (LinkedHashMap<String,LinkedHashMap<Object,Object>>)responseDVO.getM_abstractDVO().getObject();
		m_hmpAvailableMonthlyEventsForIPS = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.AVAILABLE_MONTHLY_ACTUAL_EVENT_IPS);
		m_hmpAvailableIPSEventsForIPS = outMap.get(ApplicationConstantsIF.APP_CONSTANTS.AVAILABLE_IPS_ACTUAL_EVENT_IPS);
		
		if(m_hmpAvailableIPSEventsForIPS!=null && m_hmpAvailableIPSEventsForIPS.size()>1){
			mandatoryIPS="required";
		}else{
			mandatoryIPS="notrequired";
		}
	}
	
	/**
	 * Project Id: PR03601 CART 2 Phase 3.
	 * This method is invoked on  selection of event(Available actual and IPS Both) from Part Source Tab when logged in user is IPS.
	 * It will insert 2 entries each for Part vSource and Cost Source for the selected event(Actual or IPS)
	 */
	
	public void addPartCostSourceForIPS() throws ApplicationException{
		RequestDVO requestDVO =instantiateRequestDVO();
		ResponseDVO responseDVO = null;
		boolean b_RecordAlreadyExist = false;
		SourceDVO selectedMonthlyEventPartSource=new SourceDVO();
		SourceDVO selectedIPSEventPartSource=null;

		String[] priorEventNameRevNoEndDateIPS=m_strAvailableMonthlyEventsForIPS.split("--");
		String[] priorEventNameRevNoIPS=priorEventNameRevNoEndDateIPS[0].split(":");
		selectedMonthlyEventPartSource.setM_strEventName(m_strEventName);
		selectedMonthlyEventPartSource.setM_nEventRevision(m_nEventRevision);
		selectedMonthlyEventPartSource.setM_strPriorEventName(priorEventNameRevNoIPS[0]);
		selectedMonthlyEventPartSource.setM_nPriorEventRevision(Integer.parseInt(priorEventNameRevNoIPS[1]));
		selectedMonthlyEventPartSource.setM_nSeqNumber(1);
		selectedMonthlyEventPartSource.setM_strEventSourceCode("P");//P for Part Source Actual event
		selectedMonthlyEventPartSource.setM_strPriorCostCatCode("");
		
		if(m_strAvailableIPSEventsForIPS!=null&&!m_strAvailableIPSEventsForIPS.trim().isEmpty()){
			selectedIPSEventPartSource=new SourceDVO();
			priorEventNameRevNoEndDateIPS=m_strAvailableIPSEventsForIPS.split("--");
			priorEventNameRevNoIPS=priorEventNameRevNoEndDateIPS[0].split(":");
			selectedIPSEventPartSource.setM_strEventName(m_strEventName);
			selectedIPSEventPartSource.setM_nEventRevision(m_nEventRevision);
			selectedIPSEventPartSource.setM_strPriorEventName(priorEventNameRevNoIPS[0]);
			selectedIPSEventPartSource.setM_nPriorEventRevision(Integer.parseInt(priorEventNameRevNoIPS[1]));
			selectedIPSEventPartSource.setM_nSeqNumber(1);
			selectedIPSEventPartSource.setM_strEventSourceCode("S");//S for Part Source IPS event
			selectedIPSEventPartSource.setM_strPriorCostCatCode("");
		}
		HashMap<String, Object> hmpMap = new HashMap<String, Object>();
		hmpMap.put("selectedMonthlyEventPartSource", selectedMonthlyEventPartSource);
		hmpMap.put("selectedIPSEventPartSource", selectedIPSEventPartSource);
		HashMapDVO hmdvo = new HashMapDVO();
		hmdvo.setM_hmpMap(hmpMap);
		requestDVO.setM_abstractDVO(hmdvo);
			responseDVO = eventCreationService.addPartCostSourceForIPS(requestDVO);
			HashMapDVO outDVO = (HashMapDVO)responseDVO.getM_abstractDVO();
			HashMap<String, Boolean> hmpMapOut = new HashMap<String, Boolean>();
			hmpMapOut=outDVO.getM_hmpMap();

			//Project Id: PR03601 CART 2 Phase 2: Check for handling existing records.
			if(hmpMapOut.get("b_PartSourceActualEventAlreadyExist")){
				addMessage(FacesMessage.SEVERITY_WARN, "The Part Source Actual Event you trying to add is already added.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			}else if(hmpMapOut.get("b_CostSourceActualEventAlreadyExist")){
				addMessage(FacesMessage.SEVERITY_WARN, "The Cost Source Actual Event you trying to add is already added.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			}else if(hmpMapOut.get("b_PartSourceIPSEventAlreadyExist")){
				addMessage(FacesMessage.SEVERITY_WARN, "The Part Source IPS Event you trying to add is already added.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			}else if(hmpMapOut.get("b_CostSourceIPSEventAlreadyExist")){
				addMessage(FacesMessage.SEVERITY_WARN, "The Cost Source IPS Event you trying to add is already added.", null, MESSAGE_ID_CREATE_EVENT_DETAILS);
			}
	}
	
	public ArrayList getM_arlEventList() {
		return m_arlEventList;
	}

	public void setM_arlEventList(ArrayList eventList) {
		m_arlEventList = eventList;
	}

	/**
	 * @return the m_strEventName
	 */
	public String getM_strEventName() {
		return m_strEventName;
	}

	/**
	 * @param eventName
	 *            the m_strEventName to set
	 */
	public void setM_strEventName(String eventName) {
		m_strEventName = null!=eventName?eventName.trim().toUpperCase():eventName;
	}

	/**
	 * @return the m_nEventRevision
	 */
	public int getM_nEventRevision() {
		return m_nEventRevision;
	}

	/**
	 * @param eventRevision
	 *            the m_nEventRevision to set the revision of the event
	 */
	public void setM_nEventRevision(int eventRevision) {
		m_nEventRevision = eventRevision;
	}

	/**
	 * @return the m_strEventDesc
	 */
	public String getM_strEventDesc() {
		return m_strEventDesc;
	}

	/**
	 * @param eventDesc
	 *            the m_strEventDesc to set
	 */
	public void setM_strEventDesc(String eventDesc) {
		m_strEventDesc = null!=eventDesc ? eventDesc.trim().length()>30? eventDesc.trim().toUpperCase().substring(0, 30) : eventDesc.trim().toUpperCase() : eventDesc;
	}

	/**
	 * @return the m_strEventType
	 */
	public String getM_strEventType() {
		return m_strEventType;
	}

	/**
	 * @param eventType
	 *            the m_strEventType to set
	 */
	public void setM_strEventType(String eventType) {
		m_strEventType = eventType;
	}

	/**
	 * @return the m_strProductType
	 */
	public String getM_strProductType() {
		return m_strProductType;
	}

	/**
	 * @param productType
	 *            the m_strProductType to set
	 */
	public void setM_strProductType(String productType) {
		m_strProductType = productType;
	}

	/**
	 * @return the eventCreationService
	 */
	public EventCreationService getEventCreationService() {
		return eventCreationService;
	}

	/**
	 * @param eventCreationService
	 *            the eventCreationService to set
	 */
	public void setEventCreationService(
			EventCreationService eventCreationService) {
		if (this.eventCreationService == null)
			this.eventCreationService = eventCreationService;
	}

	public List getM_eventStagesList() {
		return m_eventStagesList;

	}

	public void setM_eventStagesList(List stagesList) {
		m_eventStagesList = stagesList;
	}

	public List getEquoteList() {
		return equoteList;
	}

	public void setEquoteList(List equoteList) {
		this.equoteList = equoteList;
	}


	/**
	 * @return the m_strBudgetEventTiming
	 */
	public String getM_strBudgetEventTiming() {
		return m_strBudgetEventTiming;
	}

	/**
	 * @param budgetEventTiming
	 *            the m_strBudgetEventTiming to set
	 */
	public void setM_strBudgetEventTiming(String budgetEventTiming) {
		m_strBudgetEventTiming = budgetEventTiming;
	}

	/**
	 * @return the m_strVehicleType
	 */
	public String getM_strVehicleType() {
		return m_strVehicleType;
	}

	/**
	 * @param vehicleType
	 *            the m_strVehicleType to set
	 */
	public void setM_strVehicleType(String vehicleType) {
		m_strVehicleType = vehicleType;
	}

	

	/**
	 * @return the m_strMassProdCustomID
	 */
	public String getM_strMassProdCustomID() {
		return m_strMassProdCustomID;
	}

	/**
	 * @param massProdCustomID
	 *            the m_strMassProdCustomID to set
	 */
	public void setM_strMassProdCustomID(String massProdCustomID) {
		m_strMassProdCustomID = massProdCustomID;
	}

	/**
	 * @return the m_strModel
	 */
	public String getM_strModel() {
		return m_strModel;
	}

	/**
	 * @param model
	 *            the m_strModel to set
	 */
	public void setM_strModel(String model) {
		m_strModel = model;
	}

	/**
	 * @return the m_strEventStage
	 */
	public String getM_strEventStage() {
		return m_strEventStage;
	}

	/**
	 * @param eventStage
	 *            the m_strEventStage to set
	 */
	public void setM_strEventStage(String eventStage) {
		m_strEventStage = eventStage;
	}

	/**
	 * @return the m_strDoorCode
	 */
	public String getM_strDoorCode() {
		return m_strDoorCode;
	}

	/**
	 * @param doorCode
	 *            the m_strDoorCode to set
	 */
	public void setM_strDoorCode(String doorCode) {
		m_strDoorCode = doorCode;
	}

	/**
	 * @return the m_strNewModelCustomID
	 */
	public String getM_strNewModelCustomID() {
		return m_strNewModelCustomID;
	}

	/**
	 * @param newModelCustomID
	 *            the m_strNewModelCustomID to set
	 */
	public void setM_strNewModelCustomID(String newModelCustomID) {
		m_strNewModelCustomID = newModelCustomID;
	}

	/**
	 * @return the m_bFrame
	 */
	public boolean isM_bFrame() {
		return m_bFrame;
	}

	/**
	 * @param frame
	 *            the m_bFrame to set
	 */
	public void setM_bFrame(boolean frame) {
		m_bFrame = frame;
	}

	/**
	 * @return the m_bEngine
	 */
	public boolean isM_bEngine() {
		return m_bEngine;
	}

	/**
	 * @param engine
	 *            the m_bEngine to set
	 */
	public void setM_bEngine(boolean engine) {
		m_bEngine = engine;
	}

	/**
	 * @return the m_bMission
	 */
	public boolean isM_bMission() {
		return m_bMission;
	}

	/**
	 * @param mission
	 *            the m_bMission to set
	 */
	public void setM_bMission(boolean mission) {
		m_bMission = mission;
	}

	/**
	 * @return the m_hmpModel
	 */
	public HashMap getM_hmpModel() {
		return m_hmpModel;
	}

	/**
	 * @param model
	 *            the m_hmpModel to set
	 */
	public void setM_hmpModel(HashMap model) {
		m_hmpModel = model;
	}

	/**
	 * @return the m_hmpEventStage
	 */
	public HashMap getM_hmpEventStage() {
		return m_hmpEventStage;
	}

	/**
	 * @param eventStage
	 *            the m_hmpEventStage to set
	 */
	public void setM_hmpEventStage(HashMap eventStage) {
		m_hmpEventStage = eventStage;
	}

	/**
	 * @return the m_hmpDoorCode
	 */
	public HashMap getM_hmpDoorCode() {
		return m_hmpDoorCode;
	}

	/**
	 * @param doorCode
	 *            the m_hmpDoorCode to set
	 */
	public void setM_hmpDoorCode(HashMap doorCode) {
		m_hmpDoorCode = doorCode;
	}

	public HashMap getM_hmpEventStageCode() {
		return m_hmpEventStageCode;
	}

	public void setM_hmpEventStageCode(HashMap eventStageCode) {
		m_hmpEventStageCode = eventStageCode;
	}

	public String getM_strEventStageCodeSrch() {
		return m_strEventStageCodeSrch;
	}

	public void setM_strEventStageCodeSrch(String eventStageCodeSrch) {
		m_strEventStageCodeSrch = eventStageCodeSrch;
	}

	public String getM_strEventStageDescSrch() {
		return m_strEventStageDescSrch;
	}

	public void setM_strEventStageDescSrch(String eventStageDescSrch) {
		m_strEventStageDescSrch = eventStageDescSrch;
	}

	public String getM_strEventStageCodeDlg() {
		return m_strEventStageCodeDlg;
	}

	public void setM_strEventStageCodeDlg(String eventStageCodeDlg) {
		m_strEventStageCodeDlg = eventStageCodeDlg;
	}

	public String getM_strEventStageDescDlg() {
		return m_strEventStageDescDlg;
	}

	public void setM_strEventStageDescDlg(String eventStageDescDlg) {
		m_strEventStageDescDlg = eventStageDescDlg;
	}

	public String getM_strCollSeqDlg() {
		return m_strCollSeqDlg;
	}

	public void setM_strCollSeqDlg(String collSeqDlg) {
		m_strCollSeqDlg = collSeqDlg;
	}

	public EventStagesDVO getSelectedEventStage() {
		return selectedEventStage;
	}

	public void setSelectedEventStage(EventStagesDVO selectedEventStage) {
		this.selectedEventStage = selectedEventStage;
	}

	public Boolean getIsAddOperation() {
		return isAddOperation;
	}

	public void setIsAddOperation(Boolean isAddOperation) {
		this.isAddOperation = isAddOperation;
	}

	/**
	 * @return the m_lAvailablePartEventList
	 */
	public List<SourceDVO> getM_lAvailablePartEventList() {
		return m_lAvailablePartEventList;
	}

	/**
	 * @param availablePartEventList the m_lAvailablePartEventList to set
	 */
	public void setM_lAvailablePartEventList(List<SourceDVO> availablePartEventList) {
		m_lAvailablePartEventList = availablePartEventList;
	}

	/**
	 * @return the m_lAvailableCostEventList
	 */
	public List<SourceDVO> getM_lAvailableCostEventList() {
		return m_lAvailableCostEventList;
	}

	/**
	 * @param availableCostEventList the m_lAvailableCostEventList to set
	 */
	public void setM_lAvailableCostEventList(List<SourceDVO> availableCostEventList) {
		m_lAvailableCostEventList = availableCostEventList;
	}

	/**
	 * @return the m_lAvailableInvestmentEventList
	 */
	public List<SourceDVO> getM_lAvailableInvestmentEventList() {
		return m_lAvailableInvestmentEventList;
	}

	/**
	 * @param availableInvestmentEventList the m_lAvailableInvestmentEventList to set
	 */
	public void setM_lAvailableInvestmentEventList(
			List<SourceDVO> availableInvestmentEventList) {
		m_lAvailableInvestmentEventList = availableInvestmentEventList;
	}

	/**
	 * @return the m_lSelectedPartEventList
	 */
	public List<SourceDVO> getM_lSelectedPartEventList() {
		return m_lSelectedPartEventList;
	}

	/**
	 * @param selectedPartEventList the m_lSelectedPartEventList to set
	 */
	public void setM_lSelectedPartEventList(List<SourceDVO> selectedPartEventList) {
		m_lSelectedPartEventList = selectedPartEventList;
	}

	/**
	 * @return the m_lSelectedCostEventList
	 */
	public List<SourceDVO> getM_lSelectedCostEventList() {
		return m_lSelectedCostEventList;
	}

	/**
	 * @param selectedCostEventList the m_lSelectedCostEventList to set
	 */
	public void setM_lSelectedCostEventList(List<SourceDVO> selectedCostEventList) {
		m_lSelectedCostEventList = selectedCostEventList;
	}

	/**
	 * @return the m_lSelectedInvestmentEventList
	 */
	public List<SourceDVO> getM_lSelectedInvestmentEventList() {
		return m_lSelectedInvestmentEventList;
	}

	/**
	 * @param selectedInvestmentEventList the m_lSelectedInvestmentEventList to set
	 */
	public void setM_lSelectedInvestmentEventList(
			List<SourceDVO> selectedInvestmentEventList) {
		m_lSelectedInvestmentEventList = selectedInvestmentEventList;
	}

	/**
	 * @return the m_lSelectedRequestedApplList
	 */
	public List<RequestedApplicationDVO> getM_lSelectedRequestedApplList() {
		return m_lSelectedRequestedApplList;
	}

	/**
	 * @param selectedRequestedApplList the m_lSelectedRequestedApplList to set
	 */
	public void setM_lSelectedRequestedApplList(
			List<RequestedApplicationDVO> selectedRequestedApplList) {
		m_lSelectedRequestedApplList = selectedRequestedApplList;
	}

	/**
	 * @return the m_lRequestedApplList
	 */
	public List<RequestedApplicationDVO> getM_lRequestedApplList() {
		return m_lRequestedApplList;
	}

	/**
	 * @param requestedApplList the m_lRequestedApplList to set
	 */
	public void setM_lRequestedApplList(
			List<RequestedApplicationDVO> requestedApplList) {
		m_lRequestedApplList = requestedApplList;
	}

	/**
	 * @return the selectItem
	 */
	public SelectItem getSelectItem() {
		return selectItem;
	}

	/**
	 * @param selectItem the selectItem to set
	 */
	public void setSelectItem(SelectItem selectItem) {
		this.selectItem = selectItem;
	}

	/**
	 * @return the availableEventList
	 */
	public List<SourceDVO> getAvailableEventList() {
		return availableEventList;
	}

	/**
	 * @param availableEventList the availableEventList to set
	 */
	public void setAvailableEventList(List<SourceDVO> availableEventList) {
		this.availableEventList = availableEventList;
	}


	/**
	 * @return the m_strPartSource
	 */
	public String getM_strPartSource() {
		return m_strPartSource;
	}

	/**
	 * @param partSource the m_strPartSource to set
	 */
	public void setM_strPartSource(String partSource) {
		m_strPartSource = partSource;
	}

	/**
	 * @return the m_bConvCurrForEvent
	 */
	public Boolean getM_bConvCurrForEvent() {
		return m_bConvCurrForEvent;
	}

	/**
	 * @param convCurrForEvent the m_bConvCurrForEvent to set
	 */
	public void setM_bConvCurrForEvent(Boolean convCurrForEvent) {
		m_bConvCurrForEvent = convCurrForEvent;
	}

	/**
	 * @return the m_bE2event
	 */
	public Boolean getM_bE2event() {
		return m_bE2event;
	}

	/**
	 * @param m_be2event the m_bE2event to set
	 */
	public void setM_bE2event(Boolean m_be2event) {
		m_bE2event = m_be2event;
	}

	/**
	 * @return the m_bExcludeEventPopupList
	 */
	public Boolean getM_bExcludeEventPopupList() {
		return m_bExcludeEventPopupList;
	}

	/**
	 * @param excludeEventPopupList the m_bExcludeEventPopupList to set
	 */
	public void setM_bExcludeEventPopupList(Boolean excludeEventPopupList) {
		m_bExcludeEventPopupList = excludeEventPopupList;
	}

	/**
	 * @return the m_bGenAmortizationVol
	 */
	public Boolean getM_bGenAmortizationVol() {
		return m_bGenAmortizationVol;
	}

	/**
	 * @param genAmortizationVol the m_bGenAmortizationVol to set
	 */
	public void setM_bGenAmortizationVol(Boolean genAmortizationVol) {
		m_bGenAmortizationVol = genAmortizationVol;
	}

	

	/**
	 * @return the m_strPriorEvent
	 */
	public String getM_strPriorEvent() {
		return m_strPriorEvent;
	}

	/**
	 * @param priorEvent the m_strPriorEvent to set
	 */
	public void setM_strPriorEvent(String priorEvent) {
		m_strPriorEvent = priorEvent;
	}

	/**
	 * @return the m_strPlantTarget
	 */
	public String getM_strPlantTarget() {
		return m_strPlantTarget;
	}

	/**
	 * @param plantTarget the m_strPlantTarget to set
	 */
	public void setM_strPlantTarget(String plantTarget) {
		m_strPlantTarget = plantTarget;
	}

	/**
	 * @return the m_strModelYear
	 */
	public String getM_strModelYear() {
		return m_strModelYear;
	}

	/**
	 * @param modelYear the m_strModelYear to set
	 */
	public void setM_strModelYear(String modelYear) {
		m_strModelYear = modelYear;
	}

	/**
	 * @return the m_strProduct
	 */
	public String getM_strProduct() {
		return m_strProduct;
	}

	/**
	 * @param product the m_strProduct to set
	 */
	public void setM_strProduct(String product) {
		m_strProduct = product;
	}

	/**
	 * @return the m_strVehicle
	 */
	public String getM_strVehicle() {
		return m_strVehicle;
	}

	/**
	 * @param vehicle the m_strVehicle to set
	 */
	public void setM_strVehicle(String vehicle) {
		m_strVehicle = vehicle;
	}

	/**
	 * @return the m_strReqAppModel
	 */
	public String getM_strReqAppModel() {
		return m_strReqAppModel;
	}

	/**
	 * @param reqAppModel the m_strReqAppModel to set
	 */
	public void setM_strReqAppModel(String reqAppModel) {
		m_strReqAppModel = reqAppModel;
	}

	/**
	 * @return the m_strType
	 */
	public String getM_strType() {
		return m_strType;
	}

	/**
	 * @param type the m_strType to set
	 */
	public void setM_strType(String type) {
		m_strType = type;
	}

	/**
	 * @return the m_strOption
	 */
	public String getM_strOption() {
		return m_strOption;
	}

	/**
	 * @param option the m_strOption to set
	 */
	public void setM_strOption(String option) {
		m_strOption = option;
	}

	/**
	 * @return the m_lEventStatuslList
	 */
	public List<EventStatusDVO> getM_lEventStatuslList() {
		return m_lEventStatuslList;
	}

	/**
	 * @param eventStatuslList the m_lEventStatuslList to set
	 */
	public void setM_lEventStatuslList(List<EventStatusDVO> eventStatuslList) {
		m_lEventStatuslList = eventStatuslList;
	}

	/**
	 * @return the m_hmpPriorEvent
	 */
	public LinkedHashMap getM_hmpPriorEvent() {
		return m_hmpPriorEvent;
	}

	/**
	 * @param priorEvent the m_hmpPriorEvent to set
	 */
	public void setM_hmpPriorEvent(LinkedHashMap priorEvent) {
		m_hmpPriorEvent = priorEvent;
	}

	/**
	 * @return the m_hmpPlantTarget
	 */
	public LinkedHashMap getM_hmpPlantTarget() {
		return m_hmpPlantTarget;
	}

	/**
	 * @param plantTarget the m_hmpPlantTarget to set
	 */
	public void setM_hmpPlantTarget(LinkedHashMap plantTarget) {
		m_hmpPlantTarget = plantTarget;
	}

	/**
	 * @return the m_hmpModelYear
	 */
	public LinkedHashMap getM_hmpModelYear() {
		return m_hmpModelYear;
	}

	/**
	 * @param modelYear the m_hmpModelYear to set
	 */
	public void setM_hmpModelYear(LinkedHashMap modelYear) {
		m_hmpModelYear = modelYear;
	}

	/**
	 * @return the m_hmpProduct
	 */
	public LinkedHashMap getM_hmpProduct() {
		return m_hmpProduct;
	}

	/**
	 * @param product the m_hmpProduct to set
	 */
	public void setM_hmpProduct(LinkedHashMap product) {
		m_hmpProduct = product;
	}

	/**
	 * @return the m_hmpVehicle
	 */
	public LinkedHashMap getM_hmpVehicle() {
		return m_hmpVehicle;
	}

	/**
	 * @param vehicle the m_hmpVehicle to set
	 */
	public void setM_hmpVehicle(LinkedHashMap vehicle) {
		m_hmpVehicle = vehicle;
	}

	/**
	 * @return the m_hmpReqAppModel
	 */
	public LinkedHashMap getM_hmpReqAppModel() {
		return m_hmpReqAppModel;
	}

	/**
	 * @param reqAppModel the m_hmpReqAppModel to set
	 */
	public void setM_hmpReqAppModel(LinkedHashMap reqAppModel) {
		m_hmpReqAppModel = reqAppModel;
	}

	/**
	 * @return the m_hmpType
	 */
	public LinkedHashMap getM_hmpType() {
		return m_hmpType;
	}

	/**
	 * @param type the m_hmpType to set
	 */
	public void setM_hmpType(LinkedHashMap type) {
		m_hmpType = type;
	}

	/**
	 * @return the m_hmpOption
	 */
	public LinkedHashMap getM_hmpOption() {
		return m_hmpOption;
	}

	/**
	 * @param option the m_hmpOption to set
	 */
	public void setM_hmpOption(LinkedHashMap option) {
		m_hmpOption = option;
	}

	/**
	 * @return the m_hmpEventName
	 */
	public LinkedHashMap getM_hmpEventName() {
		return m_hmpEventName;
	}

	/**
	 * @param eventName the m_hmpEventName to set
	 */
	public void setM_hmpEventName(LinkedHashMap eventName) {
		m_hmpEventName = eventName;
	}

	/**
	 * @return the m_dataEntryList
	 */
	public DualListModel<KeyValuePairDVO> getM_dataEntryList() {
		return m_dataEntryList;
	}

	/**
	 * @param entryList the m_dataEntryList to set
	 */
	public void setM_dataEntryList(DualListModel<KeyValuePairDVO> entryList) {
		m_dataEntryList = entryList;
	}

	/**
	 * @return the m_arlExcRateList
	 */
	public List<ExchangeRateDVO> getM_arlExcRateList() {
		return m_arlExcRateList;
	}

	/**
	 * @param excRateList the m_arlExcRateList to set
	 */
	public void setM_arlExcRateList(List<ExchangeRateDVO> excRateList) {
		m_arlExcRateList = excRateList;
	}

	/**
	 * @return the m_arlFEMList
	 */
	public List<FrameEngineMissionDVO> getM_arlFEMList() {
		return m_arlFEMList;
	}

	/**
	 * @param list the m_arlFEMList to set
	 */
	public void setM_arlFEMList(List<FrameEngineMissionDVO> list) {
		m_arlFEMList = list;
	}

	/**
	 * @return the m_selectedExchngRate
	 */
	public ExchangeRateDVO getM_selectedExchngRate() {
		return m_selectedExchngRate;
	}

	/**
	 * @param exchngRate the m_selectedExchngRate to set
	 */
	public void setM_selectedExchngRate(ExchangeRateDVO exchngRate) {
		m_selectedExchngRate = exchngRate;
	}

	/**
	 * @return the m_selectedFEMLink
	 */
	public FrameEngineMissionDVO getM_selectedFEMLink() {
		return m_selectedFEMLink;
	}

	/**
	 * @param link the m_selectedFEMLink to set
	 */
	public void setM_selectedFEMLink(FrameEngineMissionDVO link) {
		m_selectedFEMLink = link;
	}

	/**
	 * @return the isDeleteEnabled
	 */
	public Boolean getIsDeleteEnabled() {
		return isDeleteEnabled;
	}

	/**
	 * @param isDeleteEnabled the isDeleteEnabled to set
	 */
	public void setIsDeleteEnabled(Boolean isDeleteEnabled) {
		this.isDeleteEnabled = isDeleteEnabled;
	}

	/**
	 * @return the m_hmapCurrency
	 */
	public LinkedHashMap getM_hmapCurrency() {
		return m_hmapCurrency;
	}

	/**
	 * @param currency the m_hmapCurrency to set
	 */
	public void setM_hmapCurrency(LinkedHashMap currency) {
		m_hmapCurrency = currency;
	}

	/**
	 * @return the m_addEditExchngRate
	 */
	public ExchangeRateDVO getM_addEditExchngRate() {
		return m_addEditExchngRate;
	}

	/**
	 * @param editExchngRate the m_addEditExchngRate to set
	 */
	public void setM_addEditExchngRate(ExchangeRateDVO editExchngRate) {
		m_addEditExchngRate = editExchngRate;
	}

	/**
	 * @return the m_addUpdateFEMDVO
	 */
	public FrameEngineMissionDVO getM_addUpdateFEMDVO() {
		return m_addUpdateFEMDVO;
	}

	/**
	 * @param updateFEMDVO the m_addUpdateFEMDVO to set
	 */
	public void setM_addUpdateFEMDVO(FrameEngineMissionDVO updateFEMDVO) {
		m_addUpdateFEMDVO = updateFEMDVO;
	}

	/**
	 * @return the m_strConfirmationMsg
	 */
	public String getM_strConfirmationMsg() {
		return m_strConfirmationMsg;
	}

	/**
	 * @param confirmationMsg the m_strConfirmationMsg to set
	 */
	public void setM_strConfirmationMsg(String confirmationMsg) {
		m_strConfirmationMsg = confirmationMsg;
	}

	/**
	 * @return the action
	 */
	public String getAction() {
		return action;
	}

	/**
	 * @param action the action to set
	 */
	public void setAction(String action) {
		this.action = action;
	}

	/**
	 * @return the m_hmapFrameMTO
	 */
	public LinkedHashMap getM_hmapFrameMTO() {
		return m_hmapFrameMTO;
	}

	/**
	 * @param frameMTO the m_hmapFrameMTO to set
	 */
	public void setM_hmapFrameMTO(LinkedHashMap frameMTO) {
		m_hmapFrameMTO = frameMTO;
	}

	/**
	 * @return the m_hmapEngineMTO
	 */
	public LinkedHashMap getM_hmapEngineMTO() {
		return m_hmapEngineMTO;
	}

	/**
	 * @param engineMTO the m_hmapEngineMTO to set
	 */
	public void setM_hmapEngineMTO(LinkedHashMap engineMTO) {
		m_hmapEngineMTO = engineMTO;
	}

	/**
	 * @return the m_hmapMissionMTO
	 */
	public LinkedHashMap getM_hmapMissionMTO() {
		return m_hmapMissionMTO;
	}

	/**
	 * @param missionMTO the m_hmapMissionMTO to set
	 */
	public void setM_hmapMissionMTO(LinkedHashMap missionMTO) {
		m_hmapMissionMTO = missionMTO;
	}

	/**
	 * @return the m_strSelectedFrameMTO
	 */
	public String getM_strSelectedFrameMTO() {
		return m_strSelectedFrameMTO;
	}

	/**
	 * @param selectedFrameMTO the m_strSelectedFrameMTO to set
	 */
	public void setM_strSelectedFrameMTO(String selectedFrameMTO) {
		m_strSelectedFrameMTO = selectedFrameMTO;
	}

	/**
	 * @return the m_strSelectedEngineMTO
	 */
	public String getM_strSelectedEngineMTO() {
		return m_strSelectedEngineMTO;
	}

	/**
	 * @param selectedEngineMTO the m_strSelectedEngineMTO to set
	 */
	public void setM_strSelectedEngineMTO(String selectedEngineMTO) {
		m_strSelectedEngineMTO = selectedEngineMTO;
	}

	/**
	 * @return the m_strSelectedMissionMTO
	 */
	public String getM_strSelectedMissionMTO() {
		return m_strSelectedMissionMTO;
	}

	/**
	 * @param selectedMissionMTO the m_strSelectedMissionMTO to set
	 */
	public void setM_strSelectedMissionMTO(String selectedMissionMTO) {
		m_strSelectedMissionMTO = selectedMissionMTO;
	}

	/**
	 * @return the m_SAvailableCostEventSourceDVO
	 */
	public SourceDVO getM_SAvailableCostEventSourceDVO() {
		return m_SAvailableCostEventSourceDVO;
	}

	/**
	 * @param availableCostEventSourceDVO the m_SAvailableCostEventSourceDVO to set
	 */
	public void setM_SAvailableCostEventSourceDVO(
			SourceDVO availableCostEventSourceDVO) {
		m_SAvailableCostEventSourceDVO = availableCostEventSourceDVO;
	}

	/**
	 * @return the m_SAvailableInvestmentEventSourceDVO
	 */
	public SourceDVO getM_SAvailableInvestmentEventSourceDVO() {
		return m_SAvailableInvestmentEventSourceDVO;
	}

	/**
	 * @param availableInvestmentEventSourceDVO the m_SAvailableInvestmentEventSourceDVO to set
	 */
	public void setM_SAvailableInvestmentEventSourceDVO(
			SourceDVO availableInvestmentEventSourceDVO) {
		m_SAvailableInvestmentEventSourceDVO = availableInvestmentEventSourceDVO;
	}

	/**
	 * @return the m_SAvailablePartEventSourceDVO
	 */
	public SourceDVO getM_SAvailablePartEventSourceDVO() {
		return m_SAvailablePartEventSourceDVO;
	}

	/**
	 * @param availablePartEventSourceDVO the m_SAvailablePartEventSourceDVO to set
	 */
	public void setM_SAvailablePartEventSourceDVO(
			SourceDVO availablePartEventSourceDVO) {
		m_SAvailablePartEventSourceDVO = availablePartEventSourceDVO;
	}

	/**
	 * @return the m_hmapFrameDetailMTO
	 */
	public LinkedHashMap getM_hmapFrameDetailMTO() {
		return m_hmapFrameDetailMTO;
	}

	/**
	 * @param frameDetailMTO the m_hmapFrameDetailMTO to set
	 */
	public void setM_hmapFrameDetailMTO(LinkedHashMap frameDetailMTO) {
		m_hmapFrameDetailMTO = frameDetailMTO;
	}

	/**
	 * @return the m_hmapEngineDetailMTO
	 */
	public LinkedHashMap getM_hmapEngineDetailMTO() {
		return m_hmapEngineDetailMTO;
	}

	/**
	 * @param engineDetailMTO the m_hmapEngineDetailMTO to set
	 */
	public void setM_hmapEngineDetailMTO(LinkedHashMap engineDetailMTO) {
		m_hmapEngineDetailMTO = engineDetailMTO;
	}

	/**
	 * @return the m_hmapMissionDetailMTO
	 */
	public LinkedHashMap getM_hmapMissionDetailMTO() {
		return m_hmapMissionDetailMTO;
	}

	/**
	 * @param missionDetailMTO the m_hmapMissionDetailMTO to set
	 */
	public void setM_hmapMissionDetailMTO(LinkedHashMap missionDetailMTO) {
		m_hmapMissionDetailMTO = missionDetailMTO;
	}

	/**
	 * @return the m_dblModelYear
	 */
	public BigDecimal getM_dblModelYear() {
		return m_dblModelYear;
	}

	/**
	 * @param modelYear the m_dblModelYear to set
	 */
	public void setM_dblModelYear(BigDecimal modelYear) {
		m_dblModelYear = modelYear;
	}

	/**
	 * @return the m_hmpDoors
	 */
	public LinkedHashMap getM_hmpDoors() {
		return m_hmpDoors;
	}

	/**
	 * @param doors the m_hmpDoors to set
	 */
	public void setM_hmpDoors(LinkedHashMap doors) {
		m_hmpDoors = doors;
	}

	/**
	 * @return the m_strDoors
	 */
	public String getM_strDoors() {
		return m_strDoors;
	}

	/**
	 * @param doors the m_strDoors to set
	 */
	public void setM_strDoors(String doors) {
		m_strDoors = doors;
	}

	/**
	 * @return the selectedEventModelCode
	 */
	public EventModelCodesDVO getSelectedEventModelCode() {
		return selectedEventModelCode;
	}

	/**
	 * @param selectedEventModelCode the selectedEventModelCode to set
	 */
	public void setSelectedEventModelCode(EventModelCodesDVO selectedEventModelCode) {
		this.selectedEventModelCode = selectedEventModelCode;
	}

	/**
	 * @return the m_eventModelCodesList
	 */
	public List getM_eventModelCodesList() {
		return m_eventModelCodesList;
	}

	/**
	 * @param modelCodesList the m_eventModelCodesList to set
	 */
	public void setM_eventModelCodesList(List modelCodesList) {
		m_eventModelCodesList = modelCodesList;
	}

	/**
	 * @return the m_strModelDlg
	 */
	public String getM_strModelDlg() {
		return m_strModelDlg;
	}

	/**
	 * @param modelDlg the m_strModelDlg to set
	 */
	public void setM_strModelDlg(String modelDlg) {
		m_strModelDlg = modelDlg;
	}

	/**
	 * @return the m_strDoorsDlg
	 */
	public String getM_strDoorsDlg() {
		return m_strDoorsDlg;
	}

	/**
	 * @param doorsDlg the m_strDoorsDlg to set
	 */
	public void setM_strDoorsDlg(String doorsDlg) {
		m_strDoorsDlg = doorsDlg;
	}

	/**
	 * @return the m_dblModelYearDlg
	 */
	public BigDecimal getM_dblModelYearDlg() {
		return m_dblModelYearDlg;
	}

	/**
	 * @param modelYearDlg the m_dblModelYearDlg to set
	 */
	public void setM_dblModelYearDlg(BigDecimal modelYearDlg) {
		m_dblModelYearDlg = modelYearDlg;
	}

	/**
	 * @return the m_dateEffBegDateDlg
	 */
	public Date getM_dateEffBegDateDlg() {
		return m_dateEffBegDateDlg;
	}

	/**
	 * @param effBegDateDlg the m_dateEffBegDateDlg to set
	 */
	public void setM_dateEffBegDateDlg(Date effBegDateDlg) {
		m_dateEffBegDateDlg = effBegDateDlg;
	}

	/**
	 * @return the m_strEventModelCodeDlg
	 */
	public String getM_strEventModelCodeDlg() {
		return m_strEventModelCodeDlg;
	}

	/**
	 * @param eventModelCodeDlg the m_strEventModelCodeDlg to set
	 */
	public void setM_strEventModelCodeDlg(String eventModelCodeDlg) {
		m_strEventModelCodeDlg = eventModelCodeDlg;
	}

	/**
	 * @return the selectedChildDlg
	 */
	public String getSelectedChildDlg() {
		return selectedChildDlg;
	}

	/**
	 * @param selectedChildDlg the selectedChildDlg to set
	 */
	public void setSelectedChildDlg(String selectedChildDlg) {
		this.selectedChildDlg = selectedChildDlg;
	}

	/**
	 * @return the childDlgHeader
	 */
	public String getChildDlgHeader() {
		return childDlgHeader;
	}

	/**
	 * @param childDlgHeader the childDlgHeader to set
	 */
	public void setChildDlgHeader(String childDlgHeader) {
		this.childDlgHeader = childDlgHeader;
	}

	/**
	 * @return the childDlgPage
	 */
	public String getChildDlgPage() {
		return childDlgPage;
	}

	/**
	 * @param childDlgPage the childDlgPage to set
	 */
	public void setChildDlgPage(String childDlgPage) {
		this.childDlgPage = childDlgPage;
	}

	/**
	 * @return the m_strSupplierNumber
	 */
	public String getM_strSupplierNumber() {
		return m_strSupplierNumber;
	}

	/**
	 * @param supplierNumber the m_strSupplierNumber to set
	 */
	public void setM_strSupplierNumber(String supplierNumber) {
		m_strSupplierNumber = supplierNumber;
	}

	/**
	 * @return the m_strHAMPlantLocCode
	 */
	public String getM_strHAMPlantLocCode() {
		return m_strHAMPlantLocCode;
	}

	/**
	 * @param plantLocCode the m_strHAMPlantLocCode to set
	 */
	public void setM_strHAMPlantLocCode(String plantLocCode) {
		m_strHAMPlantLocCode = plantLocCode;
	}

	/**
	 * @return the m_strVehicleModelCode
	 */
	public String getM_strVehicleModelCode() {
		return m_strVehicleModelCode;
	}

	/**
	 * @param vehicleModelCode the m_strVehicleModelCode to set
	 */
	public void setM_strVehicleModelCode(String vehicleModelCode) {
		m_strVehicleModelCode = vehicleModelCode;
	}

	/**
	 * @return the m_strCalcMethod
	 */
	public String getM_strCalcMethod() {
		return m_strCalcMethod;
	}

	/**
	 * @param calcMethod the m_strCalcMethod to set
	 */
	public void setM_strCalcMethod(String calcMethod) {
		m_strCalcMethod = calcMethod;
	}

	/**
	 * @return the m_strISOCurrencyCode
	 */
	public String getM_strISOCurrencyCode() {
		return m_strISOCurrencyCode;
	}

	/**
	 * @param currencyCode the m_strISOCurrencyCode to set
	 */
	public void setM_strISOCurrencyCode(String currencyCode) {
		m_strISOCurrencyCode = currencyCode;
	}

	/**
	 * @return the m_strRawMaterialCode
	 */
	public String getM_strRawMaterialCode() {
		return m_strRawMaterialCode;
	}

	/**
	 * @param rawMaterialCode the m_strRawMaterialCode to set
	 */
	public void setM_strRawMaterialCode(String rawMaterialCode) {
		m_strRawMaterialCode = rawMaterialCode;
	}

	/**
	 * @return the m_hmpSupplierNumber
	 */
	public LinkedHashMap getM_hmpSupplierNumber() {
		return m_hmpSupplierNumber;
	}

	/**
	 * @param supplierNumber the m_hmpSupplierNumber to set
	 */
	public void setM_hmpSupplierNumber(LinkedHashMap supplierNumber) {
		m_hmpSupplierNumber = supplierNumber;
	}

	/**
	 * @return the m_hmpHAMPlantLocCode
	 */
	public LinkedHashMap getM_hmpHAMPlantLocCode() {
		return m_hmpHAMPlantLocCode;
	}

	/**
	 * @param plantLocCode the m_hmpHAMPlantLocCode to set
	 */
	public void setM_hmpHAMPlantLocCode(LinkedHashMap plantLocCode) {
		m_hmpHAMPlantLocCode = plantLocCode;
	}

	/**
	 * @return the m_hmpVehicleModelCode
	 */
	public LinkedHashMap getM_hmpVehicleModelCode() {
		return m_hmpVehicleModelCode;
	}

	/**
	 * @param vehicleModelCode the m_hmpVehicleModelCode to set
	 */
	public void setM_hmpVehicleModelCode(LinkedHashMap vehicleModelCode) {
		m_hmpVehicleModelCode = vehicleModelCode;
	}

	/**
	 * @return the m_hmpCalcMethod
	 */
	public LinkedHashMap getM_hmpCalcMethod() {
		return m_hmpCalcMethod;
	}

	/**
	 * @param calcMethod the m_hmpCalcMethod to set
	 */
	public void setM_hmpCalcMethod(LinkedHashMap calcMethod) {
		m_hmpCalcMethod = calcMethod;
	}

	/**
	 * @return the m_hmpISOCurrencyCode
	 */
	public LinkedHashMap getM_hmpISOCurrencyCode() {
		return m_hmpISOCurrencyCode;
	}

	/**
	 * @param currencyCode the m_hmpISOCurrencyCode to set
	 */
	public void setM_hmpISOCurrencyCode(LinkedHashMap currencyCode) {
		m_hmpISOCurrencyCode = currencyCode;
	}

	/**
	 * @return the m_hmpRawMaterialCode
	 */
	public LinkedHashMap getM_hmpRawMaterialCode() {
		return m_hmpRawMaterialCode;
	}

	/**
	 * @param rawMaterialCode the m_hmpRawMaterialCode to set
	 */
	public void setM_hmpRawMaterialCode(LinkedHashMap rawMaterialCode) {
		m_hmpRawMaterialCode = rawMaterialCode;
	}

	/**
	 * @return the m_rawMaterialSupplierList
	 */
	public List getM_rawMaterialSupplierList() {
		return m_rawMaterialSupplierList;
	}

	/**
	 * @param materialSupplierList the m_rawMaterialSupplierList to set
	 */
	public void setM_rawMaterialSupplierList(List materialSupplierList) {
		m_rawMaterialSupplierList = materialSupplierList;
	}

	/**
	 * @return the selectedRawMaterialSupplier
	 */
	public RawMaterialSupplierDVO getSelectedRawMaterialSupplier() {
		return selectedRawMaterialSupplier;
	}

	/**
	 * @param selectedRawMaterialSupplier the selectedRawMaterialSupplier to set
	 */
	public void setSelectedRawMaterialSupplier(
			RawMaterialSupplierDVO selectedRawMaterialSupplier) {
		this.selectedRawMaterialSupplier = selectedRawMaterialSupplier;
	}

	/**
	 * @return the m_dateDateField
	 */
	public Date getM_dateDateField() {
		return m_dateDateField;
	}

	/**
	 * @param dateField the m_dateDateField to set
	 */
	public void setM_dateDateField(Date dateField) {
		m_dateDateField = dateField;
	}

	/**
	 * @return the m_decExchangeRate
	 */
	public BigDecimal getM_decExchangeRate() {
		return m_decExchangeRate;
	}

	/**
	 * @param exchangeRate the m_decExchangeRate to set
	 */
	public void setM_decExchangeRate(BigDecimal exchangeRate) {
		m_decExchangeRate = exchangeRate;
	}

	/**
	 * @return the m_dailyExchangeRateList
	 */
	public List getM_dailyExchangeRateList() {
		return m_dailyExchangeRateList;
	}

	/**
	 * @param exchangeRateList the m_dailyExchangeRateList to set
	 */
	public void setM_dailyExchangeRateList(List exchangeRateList) {
		m_dailyExchangeRateList = exchangeRateList;
	}

	/**
	 * @return the selectedDailyExchangeRate
	 */
	public DailyExchangeRateDVO getSelectedDailyExchangeRate() {
		return selectedDailyExchangeRate;
	}

	/**
	 * @param selectedDailyExchangeRate the selectedDailyExchangeRate to set
	 */
	public void setSelectedDailyExchangeRate(
			DailyExchangeRateDVO selectedDailyExchangeRate) {
		this.selectedDailyExchangeRate = selectedDailyExchangeRate;
	}

	/**
	 * @return the m_decPrice
	 */
	public BigDecimal getM_decPrice() {
		return m_decPrice;
	}

	/**
	 * @param price the m_decPrice to set
	 */
	public void setM_decPrice(BigDecimal price) {
		m_decPrice = price;
	}

	/**
	 * @return the m_strUOM
	 */
	public String getM_strUOM() {
		return m_strUOM;
	}

	/**
	 * @param m_struom the m_strUOM to set
	 */
	public void setM_strUOM(String m_struom) {
		m_strUOM = m_struom;
	}

	/**
	 * @return the selectedRawMaterialPrice
	 */
	public RawMaterialPriceDVO getSelectedRawMaterialPrice() {
		return selectedRawMaterialPrice;
	}

	/**
	 * @param selectedRawMaterialPrice the selectedRawMaterialPrice to set
	 */
	public void setSelectedRawMaterialPrice(
			RawMaterialPriceDVO selectedRawMaterialPrice) {
		this.selectedRawMaterialPrice = selectedRawMaterialPrice;
	}

	/**
	 * @return the m_rawMaterialPriceList
	 */
	public List getM_rawMaterialPriceList() {
		return m_rawMaterialPriceList;
	}

	/**
	 * @param materialPriceList the m_rawMaterialPriceList to set
	 */
	public void setM_rawMaterialPriceList(List materialPriceList) {
		m_rawMaterialPriceList = materialPriceList;
	}

	/**
	 * @return the m_hmpUOM
	 */
	public LinkedHashMap getM_hmpUOM() {
		return m_hmpUOM;
	}

	/**
	 * @param m_hmpuom the m_hmpUOM to set
	 */
	public void setM_hmpUOM(LinkedHashMap m_hmpuom) {
		m_hmpUOM = m_hmpuom;
	}

	/**
	 * @return the m_strProductIdCode
	 */
	public String getM_strProductIdCode() {
		return m_strProductIdCode;
	}

	/**
	 * @param productIdCode the m_strProductIdCode to set
	 */
	public void setM_strProductIdCode(String productIdCode) {
		m_strProductIdCode = productIdCode;
	}

	/**
	 * @return the m_strItemCode
	 */
	public String getM_strItemCode() {
		return m_strItemCode;
	}

	/**
	 * @param itemCode the m_strItemCode to set
	 */
	public void setM_strItemCode(String itemCode) {
		m_strItemCode = itemCode;
	}

	/**
	 * @return the m_strTargetModel
	 */
	public String getM_strTargetModel() {
		return m_strTargetModel;
	}

	/**
	 * @param targetModel the m_strTargetModel to set
	 */
	public void setM_strTargetModel(String targetModel) {
		m_strTargetModel = targetModel;
	}

	/**
	 * @return the m_hmpTargetModel
	 */
	public LinkedHashMap getM_hmpTargetModel() {
		return m_hmpTargetModel;
	}

	/**
	 * @param targetModel the m_hmpTargetModel to set
	 */
	public void setM_hmpTargetModel(LinkedHashMap targetModel) {
		m_hmpTargetModel = targetModel;
	}

	/**
	 * @return the m_essbaseModelList
	 */
	public List getM_essbaseModelList() {
		return m_essbaseModelList;
	}

	/**
	 * @param modelList the m_essbaseModelList to set
	 */
	public void setM_essbaseModelList(List modelList) {
		m_essbaseModelList = modelList;
	}

	/**
	 * @return the itemCodeMap
	 */
	public HashMap<String, String> getItemCodeMap() {
		return itemCodeMap;
	}

	/**
	 * @param itemCodeMap the itemCodeMap to set
	 */
	public void setItemCodeMap(HashMap<String, String> itemCodeMap) {
		this.itemCodeMap = itemCodeMap;
	}

	/**
	 * @return the selectedESSBaseModel
	 */
	public ESSBaseModelDVO getSelectedESSBaseModel() {
		return selectedESSBaseModel;
	}

	/**
	 * @param selectedESSBaseModel the selectedESSBaseModel to set
	 */
	public void setSelectedESSBaseModel(ESSBaseModelDVO selectedESSBaseModel) {
		this.selectedESSBaseModel = selectedESSBaseModel;
	}

	public BigDecimal getM_decEventRevNo() {
		return m_decEventRevNo;
	}

	public void setM_decEventRevNo(BigDecimal eventRevNo) {
		m_decEventRevNo = eventRevNo;
	}

	public String getM_strCostEventName() {
		return m_strCostEventName;
	}

	public void setM_strCostEventName(String costEventName) {
		m_strCostEventName = costEventName;
	}

	public String getM_strEventActCode() {
		return m_strEventActCode;
	}

	public void setM_strEventActCode(String eventActCode) {
		m_strEventActCode = eventActCode;
	}

	public LinkedHashMap getM_hmpEventActCode() {
		return m_hmpEventActCode;
	}

	public void setM_hmpEventActCode(LinkedHashMap eventActCode) {
		m_hmpEventActCode = eventActCode;
	}

	public LinkedHashMap getM_hmpEventNameAll() {
		return m_hmpEventNameAll;
	}

	public void setM_hmpEventNameAll(LinkedHashMap eventNameAll) {
		m_hmpEventNameAll = eventNameAll;
	}

	public String getDlgWidth() {
		return dlgWidth;
	}

	public void setDlgWidth(String dlgWidth) {
		this.dlgWidth = dlgWidth;
	}

	public String getDlgHeight() {
		return dlgHeight;
	}

	public void setDlgHeight(String dlgHeight) {
		this.dlgHeight = dlgHeight;
	}

	/**
	 * @return the m_hmpColor
	 */
	public LinkedHashMap getM_hmpColor() {
		return m_hmpColor;
	}

	/**
	 * @param color the m_hmpColor to set
	 */
	public void setM_hmpColor(LinkedHashMap color) {
		m_hmpColor = color;
	}

	/**
	 * @return the m_strColor
	 */
	public String getM_strColor() {
		return m_strColor;
	}

	/**
	 * @param color the m_strColor to set
	 */
	public void setM_strColor(String color) {
		m_strColor = color;
	}

	/**
	 * @return the m_RequestedApplDetailsDVO
	 */
	public RequestedApplicationDVO getM_RequestedApplDetailsDVO() {
		return m_RequestedApplDetailsDVO;
	}

	/**
	 * @param requestedApplDetailsDVO the m_RequestedApplDetailsDVO to set
	 */
	public void setM_RequestedApplDetailsDVO(
			RequestedApplicationDVO requestedApplDetailsDVO) {
		m_RequestedApplDetailsDVO = requestedApplDetailsDVO;
	}

	/**
	 * @return the m_strPrevTGTPTCode
	 */
	public String getM_strPrevTGTPTCode() {
		return m_strPrevTGTPTCode;
	}

	/**
	 * @param prevTGTPTCode the m_strPrevTGTPTCode to set
	 */
	public void setM_strPrevTGTPTCode(String prevTGTPTCode) {
		m_strPrevTGTPTCode = prevTGTPTCode;
	}

	/**
	 * @return the m_strPrevTGTModCode
	 */
	public String getM_strPrevTGTModCode() {
		return m_strPrevTGTModCode;
	}

	/**
	 * @param prevTGTModCode the m_strPrevTGTModCode to set
	 */
	public void setM_strPrevTGTModCode(String prevTGTModCode) {
		m_strPrevTGTModCode = prevTGTModCode;
	}

	/**
	 * @return the m_strPrevMTCType
	 */
	public String getM_strPrevMTCType() {
		return m_strPrevMTCType;
	}

	/**
	 * @param prevMTCType the m_strPrevMTCType to set
	 */
	public void setM_strPrevMTCType(String prevMTCType) {
		m_strPrevMTCType = prevMTCType;
	}

	/**
	 * @return the m_strPrevMTCOption
	 */
	public String getM_strPrevMTCOption() {
		return m_strPrevMTCOption;
	}

	/**
	 * @param prevMTCOption the m_strPrevMTCOption to set
	 */
	public void setM_strPrevMTCOption(String prevMTCOption) {
		m_strPrevMTCOption = prevMTCOption;
	}

	/**
	 * @return the m_strPrevPTColorCode
	 */
	public String getM_strPrevPTColorCode() {
		return m_strPrevPTColorCode;
	}

	/**
	 * @param prevPTColorCode the m_strPrevPTColorCode to set
	 */
	public void setM_strPrevPTColorCode(String prevPTColorCode) {
		m_strPrevPTColorCode = prevPTColorCode;
	}

	/**
	 * @return the m_bEApplicationEditFlag
	 */
	public boolean isM_bApplicationEditFlag() {
		return m_bApplicationEditFlag;
	}

	/**
	 * @param applicationEditFlag the m_bEApplicationEditFlag to set
	 */
	public void setM_bApplicationEditFlag(boolean applicationEditFlag) {
		m_bApplicationEditFlag = applicationEditFlag;
	}

	/**
	 * @return the m_bApplicationDeleteFlag
	 */
	public boolean isM_bApplicationDeleteFlag() {
		return m_bApplicationDeleteFlag;
	}

	/**
	 * @param applicationDeleteFlag the m_bApplicationDeleteFlag to set
	 */
	public void setM_bApplicationDeleteFlag(boolean applicationDeleteFlag) {
		m_bApplicationDeleteFlag = applicationDeleteFlag;
	}

	/**
	 * @return the tabActiveIndex
	 */
	public Integer getTabActiveIndex() {
		return tabActiveIndex;
	}

	/**
	 * @param tabActiveIndex the tabActiveIndex to set
	 */
	public void setTabActiveIndex(Integer tabActiveIndex) {
		this.tabActiveIndex = tabActiveIndex;
	}


	/**
	 * @return the m_lAvailableRequestedApplList
	 */
	public List<RequestedApplicationDVO> getM_lAvailableRequestedApplList() {
		return m_lAvailableRequestedApplList;
	}

	/**
	 * @param availableRequestedApplList the m_lAvailableRequestedApplList to set
	 */
	public void setM_lAvailableRequestedApplList(
			List<RequestedApplicationDVO> availableRequestedApplList) {
		m_lAvailableRequestedApplList = availableRequestedApplList;
	}

	/**
	 * @return the m_lAvailableSelectedRequestedApplList
	 */
	public List<RequestedApplicationDVO> getM_lAvailableSelectedRequestedApplList() {
		return m_lAvailableSelectedRequestedApplList;
	}

	/**
	 * @param availableSelectedRequestedApplList the m_lAvailableSelectedRequestedApplList to set
	 */
	public void setM_lAvailableSelectedRequestedApplList(
			List<RequestedApplicationDVO> availableSelectedRequestedApplList) {
		m_lAvailableSelectedRequestedApplList = availableSelectedRequestedApplList;
	}

	/**
	 * @return the m_bIsReqAppRecAvailable
	 */
	public Boolean getM_bIsReqAppRecAvailable() {
		return m_bIsReqAppRecAvailable;
	}

	/**
	 * @param isReqAppRecAvailable the m_bIsReqAppRecAvailable to set
	 */
	public void setM_bIsReqAppRecAvailable(Boolean isReqAppRecAvailable) {
		m_bIsReqAppRecAvailable = isReqAppRecAvailable;
	}

	public String getM_strLoaded() {
		return m_strLoaded;
	}

	public void setM_strLoaded(String loaded) {
		m_strLoaded = loaded;
	}

	public String getM_strModelCode() {
		return m_strModelCode;
	}

	public void setM_strModelCode(String modelCode) {
		m_strModelCode = modelCode;
	}

	public BigDecimal getM_decYear() {
		return m_decYear;
	}

	public void setM_decYear(BigDecimal year) {
		m_decYear = year;
	}

	public List getM_lEventsList() {
		return m_lEventsList;
	}

	public void setM_lEventsList(List eventsList) {
		m_lEventsList = eventsList;
	}

	public LinkedHashMap getM_hmpModelCode() {
		return m_hmpModelCode;
	}

	public void setM_hmpModelCode(LinkedHashMap modelCode) {
		m_hmpModelCode = modelCode;
	}

	public LinkedHashMap getM_hmpEventType() {
		return m_hmpEventType;
	}

	public void setM_hmpEventType(LinkedHashMap eventType) {
		m_hmpEventType = eventType;
	}

	public LinkedHashMap getM_hmpYear() {
		return m_hmpYear;
	}

	public void setM_hmpYear(LinkedHashMap year) {
		m_hmpYear = year;
	}

	public EventDVO getSelectedEventDVO() {
		return selectedEventDVO;
	}

	public void setSelectedEventDVO(EventDVO selectedEventDVO) {
		this.selectedEventDVO = selectedEventDVO;
	}

	/**
	 * @return the m_RequestedApplSelectedDVO
	 */
	public RequestedApplicationDVO getM_RequestedApplSelectedDVO() {
		return m_RequestedApplSelectedDVO;
	}

	/**
	 * @param requestedApplSelectedDVO the m_RequestedApplSelectedDVO to set
	 */
	public void setM_RequestedApplSelectedDVO(
			RequestedApplicationDVO requestedApplSelectedDVO) {
		m_RequestedApplSelectedDVO = requestedApplSelectedDVO;
	}

	/**
	 * @return the m_RequestedApplFinalDVO
	 */
	public RequestedApplicationDVO getM_RequestedApplFinalDVO() {
		return m_RequestedApplFinalDVO;
	}

	/**
	 * @param requestedApplFinalDVO the m_RequestedApplFinalDVO to set
	 */
	public void setM_RequestedApplFinalDVO(
			RequestedApplicationDVO requestedApplFinalDVO) {
		m_RequestedApplFinalDVO = requestedApplFinalDVO;
	}

	/**
	 * @return the m_lAvailableRequestedApplFinalList
	 */
	public List<RequestedApplicationDVO> getM_lAvailableRequestedApplFinalList() {
		return m_lAvailableRequestedApplFinalList;
	}

	/**
	 * @param availableRequestedApplFinalList the m_lAvailableRequestedApplFinalList to set
	 */
	public void setM_lAvailableRequestedApplFinalList(
			List<RequestedApplicationDVO> availableRequestedApplFinalList) {
		m_lAvailableRequestedApplFinalList = availableRequestedApplFinalList;
	}


	/**
	 * @return the m_mtoSearchDVO
	 */
	public MTOSearchDVO getM_mtoSearchDVO() {
		return m_mtoSearchDVO;
	}

	/**
	 * @param searchDVO the m_mtoSearchDVO to set
	 */
	public void setM_mtoSearchDVO(MTOSearchDVO searchDVO) {
		m_mtoSearchDVO = searchDVO;
	}

	/**
	 * @return the m_hmapMTOModelYear
	 */
	public LinkedHashMap getM_hmapMTOModelYear() {
		return m_hmapMTOModelYear;
	}

	/**
	 * @param modelYear the m_hmapMTOModelYear to set
	 */
	public void setM_hmapMTOModelYear(LinkedHashMap modelYear) {
		m_hmapMTOModelYear = modelYear;
	}

	/**
	 * @return the m_hmapMTOGrade
	 */
	public LinkedHashMap getM_hmapMTOGrade() {
		return m_hmapMTOGrade;
	}

	/**
	 * @param grade the m_hmapMTOGrade to set
	 */
	public void setM_hmapMTOGrade(LinkedHashMap grade) {
		m_hmapMTOGrade = grade;
	}

	/**
	 * @return the m_hmapMTOVehicle
	 */
	public LinkedHashMap getM_hmapMTOVehicle() {
		return m_hmapMTOVehicle;
	}

	/**
	 * @param vehicle the m_hmapMTOVehicle to set
	 */
	public void setM_hmapMTOVehicle(LinkedHashMap vehicle) {
		m_hmapMTOVehicle = vehicle;
	}

	/**
	 * @return the m_hmapMTODoors
	 */
	public LinkedHashMap getM_hmapMTODoors() {
		return m_hmapMTODoors;
	}

	/**
	 * @param doors the m_hmapMTODoors to set
	 */
	public void setM_hmapMTODoors(LinkedHashMap doors) {
		m_hmapMTODoors = doors;
	}

	/**
	 * @return the m_hmapMTOMarket
	 */
	public LinkedHashMap getM_hmapMTOMarket() {
		return m_hmapMTOMarket;
	}

	/**
	 * @param market the m_hmapMTOMarket to set
	 */
	public void setM_hmapMTOMarket(LinkedHashMap market) {
		m_hmapMTOMarket = market;
	}

	/**
	 * @return the m_hmapMTOModel
	 */
	public LinkedHashMap getM_hmapMTOModel() {
		return m_hmapMTOModel;
	}

	/**
	 * @param model the m_hmapMTOModel to set
	 */
	public void setM_hmapMTOModel(LinkedHashMap model) {
		m_hmapMTOModel = model;
	}

	/**
	 * @return the m_hmapMTOPlant
	 */
	public LinkedHashMap getM_hmapMTOPlant() {
		return m_hmapMTOPlant;
	}

	/**
	 * @param plant the m_hmapMTOPlant to set
	 */
	public void setM_hmapMTOPlant(LinkedHashMap plant) {
		m_hmapMTOPlant = plant;
	}

	/**
	 * @return the m_hmapMTOType
	 */
	public LinkedHashMap getM_hmapMTOType() {
		return m_hmapMTOType;
	}

	/**
	 * @param type the m_hmapMTOType to set
	 */
	public void setM_hmapMTOType(LinkedHashMap type) {
		m_hmapMTOType = type;
	}

	/**
	 * @return the m_hmapMTOCategory
	 */
	public LinkedHashMap getM_hmapMTOCategory() {
		return m_hmapMTOCategory;
	}

	/**
	 * @param category the m_hmapMTOCategory to set
	 */
	public void setM_hmapMTOCategory(LinkedHashMap category) {
		m_hmapMTOCategory = category;
	}

	/**
	 * @return the m_hmapMTOOption
	 */
	public LinkedHashMap getM_hmapMTOOption() {
		return m_hmapMTOOption;
	}

	/**
	 * @param option the m_hmapMTOOption to set
	 */
	public void setM_hmapMTOOption(LinkedHashMap option) {
		m_hmapMTOOption = option;
	}

	/**
	 * @return the m_arlMTODetail
	 */
	public List<MTOSearchDVO> getM_arlMTODetail() {
		return m_arlMTODetail;
	}

	/**
	 * @param detail the m_arlMTODetail to set
	 */
	public void setM_arlMTODetail(List<MTOSearchDVO> detail) {
		m_arlMTODetail = detail;
	}

	/**
	 * @return the m_selectedMTO
	 */
	public MTOSearchDVO getM_selectedMTO() {
		return m_selectedMTO;
	}

	/**
	 * @param m_selectedmto the m_selectedMTO to set
	 */
	public void setM_selectedMTO(MTOSearchDVO m_selectedmto) {
		m_selectedMTO = m_selectedmto;
	}

	/**
	 * @return the m_strMTOSearchType
	 */
	public String getM_strMTOSearchType() {
		return m_strMTOSearchType;
	}

	/**
	 * @param searchType the m_strMTOSearchType to set
	 */
	public void setM_strMTOSearchType(String searchType) {
		m_strMTOSearchType = searchType;
	}

	/**
	 * @return the m_EventStatusDVO
	 */
	public EventStatusDVO getM_EventStatusDVO() {
		return m_EventStatusDVO;
	}

	/**
	 * @param eventStatusDVO the m_EventStatusDVO to set
	 */
	public void setM_EventStatusDVO(EventStatusDVO eventStatusDVO) {
		m_EventStatusDVO = eventStatusDVO;
	}

	/**
	 * @return the m_bLoaded
	 */
	public boolean isM_bLoaded() {
		return m_bLoaded;
	}

	/**
	 * @param loaded the m_bLoaded to set
	 */
	public void setM_bLoaded(boolean loaded) {
		m_bLoaded = loaded;
	}

	/**
	 * @return the m_dateFrameDate
	 */
	public Date getM_dateFrameDate() {
		return m_dateFrameDate;
	}

	/**
	 * @param frameDate the m_dateFrameDate to set
	 */
	public void setM_dateFrameDate(Date frameDate) {
		m_dateFrameDate = frameDate;
	}

	/**
	 * @return the m_dateEngineDate
	 */
	public Date getM_dateEngineDate() {
		return m_dateEngineDate;
	}

	/**
	 * @param engineDate the m_dateEngineDate to set
	 */
	public void setM_dateEngineDate(Date engineDate) {
		m_dateEngineDate = engineDate;
	}

	/**
	 * @return the m_dateMissionDate
	 */
	public Date getM_dateMissionDate() {
		return m_dateMissionDate;
	}

	/**
	 * @param missionDate the m_dateMissionDate to set
	 */
	public void setM_dateMissionDate(Date missionDate) {
		m_dateMissionDate = missionDate;
	}

	/**
	 * @return the m_strMassProdYear
	 */
	public String getM_strMassProdYear() {
		return m_strMassProdYear;
	}

	/**
	 * @param massProdYear the m_strMassProdYear to set
	 */
	public void setM_strMassProdYear(String massProdYear) {
		m_strMassProdYear = massProdYear;
	}

	/**
	 * @return the m_strMassProdMonth
	 */
	public String getM_strMassProdMonth() {
		return m_strMassProdMonth;
	}

	/**
	 * @param massProdMonth the m_strMassProdMonth to set
	 */
	public void setM_strMassProdMonth(String massProdMonth) {
		m_strMassProdMonth = massProdMonth;
	}

	/**
	 * @return the m_strActionEvent
	 */
	public String getM_strActionEvent() {
		return m_strActionEvent;
	}

	/**
	 * @param actionEvent the m_strActionEvent to set
	 */
	public void setM_strActionEvent(String actionEvent) {
		m_strActionEvent = actionEvent;
	}

	/**
	 * @return the m_bCreateEventFlag
	 */
	public boolean isM_bCreateEventFlag() {
		return m_bCreateEventFlag;
	}

	/**
	 * @param createEventFlag the m_bCreateEventFlag to set
	 */
	public void setM_bCreateEventFlag(boolean createEventFlag) {
		m_bCreateEventFlag = createEventFlag;
	}

	/**
	 * @return the m_bIsCreateEvent
	 */
	public boolean isM_bIsCreateEvent() {
		return m_bIsCreateEvent;
	}

	/**
	 * @param isCreateEvent the m_bIsCreateEvent to set
	 */
	public void setM_bIsCreateEvent(boolean isCreateEvent) {
		m_bIsCreateEvent = isCreateEvent;
	}

	/**
	 * @return the m_lAvailablePartEventListFltr
	 */
	public List<SourceDVO> getM_lAvailablePartEventListFltr() {
		return m_lAvailablePartEventListFltr;
	}

	/**
	 * @param availablePartEventListFltr the m_lAvailablePartEventListFltr to set
	 */
	public void setM_lAvailablePartEventListFltr(
			List<SourceDVO> availablePartEventListFltr) {
		m_lAvailablePartEventListFltr = availablePartEventListFltr;
	}

	/**
	 * @return the m_strCreateEventType
	 */
	public String getM_strCreateEventType() {
		return m_strCreateEventType;
	}

	/**
	 * @param createEventType the m_strCreateEventType to set
	 */
	public void setM_strCreateEventType(String createEventType) {
		m_strCreateEventType = createEventType;
	}

	/**
	 * @return the m_hmapAvailableActualEvents
	 */
	public LinkedHashMap getM_hmapAvailableActualEvents() {
		return m_hmapAvailableActualEvents;
	}

	/**
	 * @param availableActualEvents the m_hmapAvailableActualEvents to set
	 */
	public void setM_hmapAvailableActualEvents(LinkedHashMap availableActualEvents) {
		m_hmapAvailableActualEvents = availableActualEvents;
	}

	/**
	 * @return the m_hmapAvailableBudgetEvents
	 */
	public LinkedHashMap getM_hmapAvailableBudgetEvents() {
		return m_hmapAvailableBudgetEvents;
	}

	/**
	 * @param availableBudgetEvents the m_hmapAvailableBudgetEvents to set
	 */
	public void setM_hmapAvailableBudgetEvents(LinkedHashMap availableBudgetEvents) {
		m_hmapAvailableBudgetEvents = availableBudgetEvents;
	}

	/**
	 * @return the m_strAvailableActualEvents
	 */
	public String getM_strAvailableActualEvents() {
		return m_strAvailableActualEvents;
	}

	/**
	 * @param availableActualEvents the m_strAvailableActualEvents to set
	 */
	public void setM_strAvailableActualEvents(String availableActualEvents) {
		m_strAvailableActualEvents = availableActualEvents;
	}

	/**
	 * @return the m_strAvailableBudgetEvents
	 */
	public String getM_strAvailableBudgetEvents() {
		return m_strAvailableBudgetEvents;
	}

	/**
	 * @param availableBudgetEvents the m_strAvailableBudgetEvents to set
	 */
	public void setM_strAvailableBudgetEvents(String availableBudgetEvents) {
		m_strAvailableBudgetEvents = availableBudgetEvents;
	}

	/**
	 * @return the m_dateCostEffDate
	 */
	public Date getM_dateCostEffDate() {
		return m_dateCostEffDate;
	}

	/**
	 * @param costEffDate the m_dateCostEffDate to set
	 */
	public void setM_dateCostEffDate(Date costEffDate) {
		m_dateCostEffDate = costEffDate;
	}

	/**
	 * @return the m_dateBudgetEffDate
	 */
	public Date getM_dateBudgetEffDate() {
		return m_dateBudgetEffDate;
	}

	/**
	 * @param budgetEffDate the m_dateBudgetEffDate to set
	 */
	public void setM_dateBudgetEffDate(Date budgetEffDate) {
		m_dateBudgetEffDate = budgetEffDate;
	}

	

	/**
	 * @return the m_lAvailableCostEventListFltr
	 */
	public List<SourceDVO> getM_lAvailableCostEventListFltr() {
		return m_lAvailableCostEventListFltr;
	}

	/**
	 * @param availableCostEventListFltr the m_lAvailableCostEventListFltr to set
	 */
	public void setM_lAvailableCostEventListFltr(
			List<SourceDVO> availableCostEventListFltr) {
		m_lAvailableCostEventListFltr = availableCostEventListFltr;
	}

	/**
	 * @return the m_lAvailableInvestmentEventListFltr
	 */
	public List<SourceDVO> getM_lAvailableInvestmentEventListFltr() {
		return m_lAvailableInvestmentEventListFltr;
	}

	/**
	 * @param availableInvestmentEventListFltr the m_lAvailableInvestmentEventListFltr to set
	 */
	public void setM_lAvailableInvestmentEventListFltr(
			List<SourceDVO> availableInvestmentEventListFltr) {
		m_lAvailableInvestmentEventListFltr = availableInvestmentEventListFltr;
	}

	/**
	 * @return the m_strKIYear
	 */
	public String getM_strKIYear() {
		return m_strKIYear;
	}

	/**
	 * @param year the m_strKIYear to set
	 */
	public void setM_strKIYear(String year) {
		m_strKIYear = year;
	}

	/**
	 * @return the m_bCostChangeReasonFlag
	 */
	public boolean isM_bCostChangeReasonFlag() {
		return m_bCostChangeReasonFlag;
	}

	/**
	 * @param costChangeReasonFlag the m_bCostChangeReasonFlag to set
	 */
	public void setM_bCostChangeReasonFlag(boolean costChangeReasonFlag) {
		m_bCostChangeReasonFlag = costChangeReasonFlag;
	}

	/**
	 * @return the m_CostChangeReasonSelectedDVO
	 */
	public CostChangeReasonDVO getM_CostChangeReasonSelectedDVO() {
		return m_CostChangeReasonSelectedDVO;
	}

	/**
	 * @param costChangeReasonSelectedDVO the m_CostChangeReasonSelectedDVO to set
	 */
	public void setM_CostChangeReasonSelectedDVO(
			CostChangeReasonDVO costChangeReasonSelectedDVO) {
		m_CostChangeReasonSelectedDVO = costChangeReasonSelectedDVO;
	}

	/**
	 * @return the m_lCostChangeReasonlList
	 */
	public List<CostChangeReasonDVO> getM_lCostChangeReasonlList() {
		return m_lCostChangeReasonlList;
	}

	/**
	 * @param costChangeReasonlList the m_lCostChangeReasonlList to set
	 */
	public void setM_lCostChangeReasonlList(
			List<CostChangeReasonDVO> costChangeReasonlList) {
		m_lCostChangeReasonlList = costChangeReasonlList;
	}

	/**
	 * @return the m_lCostBegEffDateList
	 */
	public List<CostChangeReasonDVO> getM_lCostBegEffDateList() {
		return m_lCostBegEffDateList;
	}

	/**
	 * @param costBegEffDateList the m_lCostBegEffDateList to set
	 */
	public void setM_lCostBegEffDateList(
			List<CostChangeReasonDVO> costBegEffDateList) {
		m_lCostBegEffDateList = costBegEffDateList;
	}

	/**
	 * @return the m_CostBegEffDateSelectedDVO
	 */
	public CostChangeReasonDVO getM_CostBegEffDateSelectedDVO() {
		return m_CostBegEffDateSelectedDVO;
	}

	/**
	 * @param costBegEffDateSelectedDVO the m_CostBegEffDateSelectedDVO to set
	 */
	public void setM_CostBegEffDateSelectedDVO(
			CostChangeReasonDVO costBegEffDateSelectedDVO) {
		m_CostBegEffDateSelectedDVO = costBegEffDateSelectedDVO;
	}

	/**
	 * @return the m_strEventNameCreate
	 */
	public String getM_strEventNameCreate() {
		return m_strEventNameCreate;
	}

	/**
	 * @param eventNameCreate the m_strEventNameCreate to set
	 */
	public void setM_strEventNameCreate(String eventNameCreate) {
		m_strEventNameCreate = null!=eventNameCreate?eventNameCreate.trim().toUpperCase():eventNameCreate;
	}

	/**
	 * @return the m_hmapAvailableActualEventsDtls
	 */
	public LinkedHashMap getM_hmapAvailableActualEventsDtls() {
		return m_hmapAvailableActualEventsDtls;
	}

	/**
	 * @param availableActualEventsDtls the m_hmapAvailableActualEventsDtls to set
	 */
	public void setM_hmapAvailableActualEventsDtls(
			LinkedHashMap availableActualEventsDtls) {
		m_hmapAvailableActualEventsDtls = availableActualEventsDtls;
	}

	/**
	 * @return the m_hmapAvailableBudgetEventsDtls
	 */
	public LinkedHashMap getM_hmapAvailableBudgetEventsDtls() {
		return m_hmapAvailableBudgetEventsDtls;
	}

	/**
	 * @param availableBudgetEventsDtls the m_hmapAvailableBudgetEventsDtls to set
	 */
	public void setM_hmapAvailableBudgetEventsDtls(
			LinkedHashMap availableBudgetEventsDtls) {
		m_hmapAvailableBudgetEventsDtls = availableBudgetEventsDtls;
	}

	/**
	 * @return the m_strActionCostChangeReason
	 */
	public String getM_strActionCostChangeReason() {
		return m_strActionCostChangeReason;
	}

	/**
	 * @param actionCostChangeReason the m_strActionCostChangeReason to set
	 */
	public void setM_strActionCostChangeReason(String actionCostChangeReason) {
		m_strActionCostChangeReason = actionCostChangeReason;
	}

	/**
	 * @return the m_strCostChangeReasonFlag
	 */
	public String getM_strCostChangeReasonFlag() {
		return m_strCostChangeReasonFlag;
	}

	/**
	 * @param costChangeReasonFlag the m_strCostChangeReasonFlag to set
	 */
	public void setM_strCostChangeReasonFlag(String costChangeReasonFlag) {
		m_strCostChangeReasonFlag = costChangeReasonFlag;
	}

	/**
	 * @return the m_hmpCostCategory
	 */
	public HashMap getM_hmpCostCategory() {
		return m_hmpCostCategory;
	}

	/**
	 * @param costCategory the m_hmpCostCategory to set
	 */
	public void setM_hmpCostCategory(HashMap costCategory) {
		m_hmpCostCategory = costCategory;
	}

	/**
	 * @return the m_hmpCostChangeCode
	 */
	public HashMap getM_hmpCostChangeCode() {
		return m_hmpCostChangeCode;
	}

	/**
	 * @param costChangeCode the m_hmpCostChangeCode to set
	 */
	public void setM_hmpCostChangeCode(HashMap costChangeCode) {
		m_hmpCostChangeCode = costChangeCode;
	}

	/**
	 * @return the m_strCostCategory
	 */
	public String getM_strCostCategory() {
		return m_strCostCategory;
	}

	/**
	 * @param costCategory the m_strCostCategory to set
	 */
	public void setM_strCostCategory(String costCategory) {
		m_strCostCategory = costCategory;
	}

	/**
	 * @return the m_strCostChangeCode
	 */
	public String getM_strCostChangeCode() {
		return m_strCostChangeCode;
	}

	/**
	 * @param costChangeCode the m_strCostChangeCode to set
	 */
	public void setM_strCostChangeCode(String costChangeCode) {
		m_strCostChangeCode = costChangeCode;
	}

	/**
	 * @return the m_strPriority
	 */
	public String getM_strPriority() {
		return m_strPriority;
	}

	/**
	 * @param priority the m_strPriority to set
	 */
	public void setM_strPriority(String priority) {
		m_strPriority = priority;
	}

	/**
	 * @return the m_strConfirmationMsgCCR
	 */
	public String getM_strConfirmationMsgCCR() {
		return m_strConfirmationMsgCCR;
	}

	/**
	 * @param confirmationMsgCCR the m_strConfirmationMsgCCR to set
	 */
	public void setM_strConfirmationMsgCCR(String confirmationMsgCCR) {
		m_strConfirmationMsgCCR = confirmationMsgCCR;
	}

	/**
	 * @return the m_strActionCostCategCode
	 */
	public String getM_strActionCostCategCode() {
		return m_strActionCostCategCode;
	}

	/**
	 * @param actionCostCategCode the m_strActionCostCategCode to set
	 */
	public void setM_strActionCostCategCode(String actionCostCategCode) {
		m_strActionCostCategCode = actionCostCategCode;
	}

	/**
	 * @return the m_bCostCategSelectionFlag
	 */
	public boolean isM_bCostCategSelectionFlag() {
		return m_bCostCategSelectionFlag;
	}

	/**
	 * @param costCategSelectionFlag the m_bCostCategSelectionFlag to set
	 */
	public void setM_bCostCategSelectionFlag(boolean costCategSelectionFlag) {
		m_bCostCategSelectionFlag = costCategSelectionFlag;
	}

	/**
	 * @return the m_strCostCategCode
	 */
	public String getM_strCostCategCode() {
		return m_strCostCategCode;
	}

	/**
	 * @param costCategCode the m_strCostCategCode to set
	 */
	public void setM_strCostCategCode(String costCategCode) {
		m_strCostCategCode = costCategCode;
	}

	/**
	 * @return the m_bCostCategDlgOpenFlag
	 */
	public boolean isM_bCostCategDlgOpenFlag() {
		return m_bCostCategDlgOpenFlag;
	}

	/**
	 * @param costCategDlgOpenFlag the m_bCostCategDlgOpenFlag to set
	 */
	public void setM_bCostCategDlgOpenFlag(boolean costCategDlgOpenFlag) {
		m_bCostCategDlgOpenFlag = costCategDlgOpenFlag;
	}

	/**
	 * @return the m_bRequestedApplicationLoadScreen
	 */
	public boolean isM_bRequestedApplicationLoadScreen() {
		return m_bRequestedApplicationLoadScreen;
	}

	/**
	 * @param requestedApplicationLoadScreen the m_bRequestedApplicationLoadScreen to set
	 */
	public void setM_bRequestedApplicationLoadScreen(
			boolean requestedApplicationLoadScreen) {
		m_bRequestedApplicationLoadScreen = requestedApplicationLoadScreen;
	}

	/**
	 * @return the m_strConfirmationMsgApplication
	 */
	public String getM_strConfirmationMsgApplication() {
		return m_strConfirmationMsgApplication;
	}

	/**
	 * @param confirmationMsgApplication the m_strConfirmationMsgApplication to set
	 */
	public void setM_strConfirmationMsgApplication(String confirmationMsgApplication) {
		m_strConfirmationMsgApplication = confirmationMsgApplication;
	}

	/**
	 * @return the m_strActionApplication
	 */
	public String getM_strActionApplication() {
		return m_strActionApplication;
	}

	/**
	 * @param actionApplication the m_strActionApplication to set
	 */
	public void setM_strActionApplication(String actionApplication) {
		m_strActionApplication = actionApplication;
	}

	/**
	 * @return the m_lAvailableRequestedApplListFltr
	 */
	public List<RequestedApplicationDVO> getM_lAvailableRequestedApplListFltr() {
		return m_lAvailableRequestedApplListFltr;
	}

	/**
	 * @param availableRequestedApplListFltr the m_lAvailableRequestedApplListFltr to set
	 */
	public void setM_lAvailableRequestedApplListFltr(
			List<RequestedApplicationDVO> availableRequestedApplListFltr) {
		m_lAvailableRequestedApplListFltr = availableRequestedApplListFltr;
	}

	/**
	 * @return the m_lAvailableRequestedApplFinalListFltr
	 */
	public List<RequestedApplicationDVO> getM_lAvailableRequestedApplFinalListFltr() {
		return m_lAvailableRequestedApplFinalListFltr;
	}

	/**
	 * @param availableRequestedApplFinalListFltr the m_lAvailableRequestedApplFinalListFltr to set
	 */
	public void setM_lAvailableRequestedApplFinalListFltr(
			List<RequestedApplicationDVO> availableRequestedApplFinalListFltr) {
		m_lAvailableRequestedApplFinalListFltr = availableRequestedApplFinalListFltr;
	}

	/**
	 * @return the m_bCarryFwdPrevEvent
	 */
	public boolean isM_bCarryFwdPrevEvent() {
		return m_bCarryFwdPrevEvent;
	}

	/**
	 * @param carryFwdPrevEvent the m_bCarryFwdPrevEvent to set
	 */
	public void setM_bCarryFwdPrevEvent(boolean carryFwdPrevEvent) {
		m_bCarryFwdPrevEvent = carryFwdPrevEvent;
	}

	/**
	 * @return the m_datePhPayStartDate
	 */
	public Date getM_datePhPayStartDate() {
		return m_datePhPayStartDate;
	}

	/**
	 * @param phPayStartDate the m_datePhPayStartDate to set
	 */
	public void setM_datePhPayStartDate(Date phPayStartDate) {
		m_datePhPayStartDate = phPayStartDate;
	}

	/**
	 * @return the m_datePhPayEndDate
	 */
	public Date getM_datePhPayEndDate() {
		return m_datePhPayEndDate;
	}

	/**
	 * @param phPayEndDate the m_datePhPayEndDate to set
	 */
	public void setM_datePhPayEndDate(Date phPayEndDate) {
		m_datePhPayEndDate = phPayEndDate;
	}

	/**
	 * @return the m_bFEMLinkEnableFlag
	 */
	public boolean isM_bFEMLinkEnableFlag() {
		return m_bFEMLinkEnableFlag;
	}

	/**
	 * @param linkEnableFlag the m_bFEMLinkEnableFlag to set
	 */
	public void setM_bFEMLinkEnableFlag(boolean linkEnableFlag) {
		m_bFEMLinkEnableFlag = linkEnableFlag;
	}


	/**
	 * @return the m_strBreadCrumbText
	 */
	public String getM_strBreadCrumbText() {
		return m_strBreadCrumbText;
	}

	/**
	 * @param breadCrumbText the m_strBreadCrumbText to set
	 */
	public void setM_strBreadCrumbText(String breadCrumbText) {
		m_strBreadCrumbText = breadCrumbText;
	}


	public List<KeyValuePairDVO> getM_lDataEntryUnFrozenList() {
		return m_lDataEntryUnFrozenList;
	}

	public void setM_lDataEntryUnFrozenList(
			List<KeyValuePairDVO> dataEntryUnFrozenList) {
		m_lDataEntryUnFrozenList = dataEntryUnFrozenList;
	}

	public List<KeyValuePairDVO> getM_lDataEntryFrozenList() {
		return m_lDataEntryFrozenList;
	}

	public void setM_lDataEntryFrozenList(List<KeyValuePairDVO> dataEntryFrozenList) {
		m_lDataEntryFrozenList = dataEntryFrozenList;
	}

	public KeyValuePairDVO getRemoveDataEntry() {
		return removeDataEntry;
	}

	public void setRemoveDataEntry(KeyValuePairDVO removeDataEntry) {
		this.removeDataEntry = removeDataEntry;
	}

	public KeyValuePairDVO getAddDataEntry() {
		return addDataEntry;
	}

	public void setAddDataEntry(KeyValuePairDVO addDataEntry) {
		this.addDataEntry = addDataEntry;
	}

	/**
	 * @return the m_nBudgetMonth
	 */
	public Integer getM_nBudgetMonth() {
		return m_nBudgetMonth;
	}

	/**
	 * @param budgetMonth the m_nBudgetMonth to set
	 */
	public void setM_nBudgetMonth(Integer budgetMonth) {
		m_nBudgetMonth = budgetMonth;
	}

	/**
	 * @return the m_SelectedPartEventSourceDVO
	 */
	public SourceDVO getM_SelectedPartEventSourceDVO() {
		return m_SelectedPartEventSourceDVO;
	}

	/**
	 * @param selectedPartEventSourceDVO the m_SelectedPartEventSourceDVO to set
	 */
	public void setM_SelectedPartEventSourceDVO(SourceDVO selectedPartEventSourceDVO) {
		m_SelectedPartEventSourceDVO = selectedPartEventSourceDVO;
	}

	/**
	 * @return the m_SelectedCostEventSourceDVO
	 */
	public SourceDVO getM_SelectedCostEventSourceDVO() {
		return m_SelectedCostEventSourceDVO;
	}

	/**
	 * @param selectedCostEventSourceDVO the m_SelectedCostEventSourceDVO to set
	 */
	public void setM_SelectedCostEventSourceDVO(SourceDVO selectedCostEventSourceDVO) {
		m_SelectedCostEventSourceDVO = selectedCostEventSourceDVO;
	}

	/**
	 * @return the m_SelectedInvestmentEventSourceDVO
	 */
	public SourceDVO getM_SelectedInvestmentEventSourceDVO() {
		return m_SelectedInvestmentEventSourceDVO;
	}

	/**
	 * @param selectedInvestmentEventSourceDVO the m_SelectedInvestmentEventSourceDVO to set
	 */
	public void setM_SelectedInvestmentEventSourceDVO(
			SourceDVO selectedInvestmentEventSourceDVO) {
		m_SelectedInvestmentEventSourceDVO = selectedInvestmentEventSourceDVO;
	}

	/**
	 * @return the m_bResetSearchFieldParams
	 */
	public boolean isM_bResetSearchFieldParams() {
		return m_bResetSearchFieldParams;
	}

	/**
	 * @param resetSearchFieldParams the m_bResetSearchFieldParams to set
	 */
	public void setM_bResetSearchFieldParams(boolean resetSearchFieldParams) {
		m_bResetSearchFieldParams = resetSearchFieldParams;
	}

	/**
	 * @return the m_strEventYear
	 */
	public String getM_strEventYear() {
		return m_strEventYear;
	}

	/**
	 * @param eventYear the m_strEventYear to set
	 */
	public void setM_strEventYear(String eventYear) {
		m_strEventYear = eventYear;
	}


	/**
	 * @return the m_bCreateEventTypeMsgFlag
	 */
	public boolean isM_bCreateEventTypeMsgFlag() {
		return m_bCreateEventTypeMsgFlag;
	}

	/**
	 * @param createEventTypeMsgFlag the m_bCreateEventTypeMsgFlag to set
	 */
	public void setM_bCreateEventTypeMsgFlag(boolean createEventTypeMsgFlag) {
		m_bCreateEventTypeMsgFlag = createEventTypeMsgFlag;
	}

	public EventDVO getEventSearchDVO() {
		return eventSearchDVO;
	}

	public void setEventSearchDVO(EventDVO eventSearchDVO) {
		this.eventSearchDVO = eventSearchDVO;
	}

	public String getM_strParentPage() {
		return m_strParentPage;
	}

	public boolean isM_bDescriptionEditable() {
		return m_bDescriptionEditable;
	}

	public void setM_bDescriptionEditable(boolean descriptionEditable) {
		m_bDescriptionEditable = descriptionEditable;
	}

	public void setM_strParentPage(String parentPage) {
		m_strParentPage = parentPage;
	}

	/**
	 * @return the m_RequestedApplicationDVO
	 */
	public RequestedApplicationDVO getM_RequestedApplicationDVO() {
		return m_RequestedApplicationDVO;
	}

	/**
	 * @param requestedApplicationDVO the m_RequestedApplicationDVO to set
	 */
	public void setM_RequestedApplicationDVO(
			RequestedApplicationDVO requestedApplicationDVO) {
		m_RequestedApplicationDVO = requestedApplicationDVO;
	}

	/**
	 * @return the m_hmpModelDetails
	 */
	public HashMap getM_hmpModelDetails() {
		return m_hmpModelDetails;
	}

	/**
	 * @param modelDetails the m_hmpModelDetails to set
	 */
	public void setM_hmpModelDetails(HashMap modelDetails) {
		m_hmpModelDetails = modelDetails;
	}

	/**
	 * @return the m_bAddClickedFromSearchScreen
	 */
	public boolean isM_bAddClickedFromSearchScreen() {
		return m_bAddClickedFromSearchScreen;
	}

	/**
	 * @param addClickedFromSearchScreen the m_bAddClickedFromSearchScreen to set
	 */
	public void setM_bAddClickedFromSearchScreen(boolean addClickedFromSearchScreen) {
		m_bAddClickedFromSearchScreen = addClickedFromSearchScreen;
	}

	/**
	 * @return the m_bClearButtonClicked
	 */
	public boolean isM_bClearButtonClicked() {
		return m_bClearButtonClicked;
	}

	/**
	 * @param clearButtonClicked the m_bClearButtonClicked to set
	 */
	public void setM_bClearButtonClicked(boolean clearButtonClicked) {
		m_bClearButtonClicked = clearButtonClicked;
	}

	/**
	 * @return the m_bReqAppFindNowClicked
	 */
	public boolean isM_bReqAppFindNowClicked() {
		return m_bReqAppFindNowClicked;
	}

	/**
	 * @param reqAppFindNowClicked the m_bReqAppFindNowClicked to set
	 */
	public void setM_bReqAppFindNowClicked(boolean reqAppFindNowClicked) {
		m_bReqAppFindNowClicked = reqAppFindNowClicked;
	}

	public List<String> getCustomIdList() {
		return customIdList;
	}

	public void setCustomIdList(List<String> customIdList) {
		this.customIdList = customIdList;
	}

	
	public HashMap getM_hmpMassProdCustomId() {
		return m_hmpMassProdCustomId;
	}

	public void setM_hmpMassProdCustomId(HashMap massProdCustomId) {
		m_hmpMassProdCustomId = massProdCustomId;
	}

	public boolean getM_bIsCreateModify() {
		return m_bIsCreateModify;
	}

	public void setM_bIsCreateModify(boolean m_bIsCreateModify) {
		this.m_bIsCreateModify = m_bIsCreateModify;
	}

	public String getM_strBeginDate() {
		return m_strBeginDate;
	}

	public void setM_strBeginDate(String beginDate) {
		m_strBeginDate = beginDate;
	}

	public String getM_strEndDate() {
		return m_strEndDate;
	}

	public void setM_strEndDate(String endDate) {
		m_strEndDate = endDate;
	}

	public List<SourceDVO> getM_lAvailableCostSourceNewModelEventList() {
		return m_lAvailableCostSourceNewModelEventList;
	}

	public void setM_lAvailableCostSourceNewModelEventList(
			List<SourceDVO> availableCostSourceNewModelEventList) {
		m_lAvailableCostSourceNewModelEventList = availableCostSourceNewModelEventList;
	}

	public SourceDVO getM_SelectedCostNewModelEventSourceDVO() {
		return m_SelectedCostNewModelEventSourceDVO;
	}

	public void setM_SelectedCostNewModelEventSourceDVO(
			SourceDVO selectedCostNewModelEventSourceDVO) {
		m_SelectedCostNewModelEventSourceDVO = selectedCostNewModelEventSourceDVO;
	}

	public SourceDVO getM_SCostNewModelEventSourceDVO() {
		return m_SCostNewModelEventSourceDVO;
	}

	public void setM_SCostNewModelEventSourceDVO(
			SourceDVO costNewModelEventSourceDVO) {
		m_SCostNewModelEventSourceDVO = costNewModelEventSourceDVO;
	}

	public List<SourceDVO> getM_lSelectedCostSourceNewModelEventList() {
		return m_lSelectedCostSourceNewModelEventList;
	}

	public void setM_lSelectedCostSourceNewModelEventList(
			List<SourceDVO> selectedCostSourceNewModelEventList) {
		m_lSelectedCostSourceNewModelEventList = selectedCostSourceNewModelEventList;
	}

	public List<SourceDVO> getM_lAvailableCostSourceNewModelEventListFltr() {
		return m_lAvailableCostSourceNewModelEventListFltr;
	}

	public void setM_lAvailableCostSourceNewModelEventListFltr(
			List<SourceDVO> availableCostSourceNewModelEventListFltr) {
		m_lAvailableCostSourceNewModelEventListFltr = availableCostSourceNewModelEventListFltr;
	}
	
	public String getM_strE2aYear() {
		return m_strE2aYear;
	}

	public void setM_strE2aYear(String m_strE2aYear) {
		this.m_strE2aYear = m_strE2aYear;
	}

	public String getM_strE2aCustomID() {
		return m_strE2aCustomID;
	}

	public void setM_strE2aCustomID(String m_strE2aCustomID) {
		this.m_strE2aCustomID = m_strE2aCustomID;
	}

	public String getM_strE2aEventName() {
		return m_strE2aEventName;
	}

	public void setM_strE2aEventName(String m_strE2aEventName) {
		this.m_strE2aEventName = m_strE2aEventName!=null ? m_strE2aEventName.toUpperCase() : m_strE2aEventName;
	}

	public int getM_nE2aEventRevision() {
		return m_nE2aEventRevision;
	}

	public void setM_nE2aEventRevision(int m_nE2aEventRevision) {
		this.m_nE2aEventRevision = m_nE2aEventRevision;
	}

	public String getM_strE2aEventDesc() {
		return m_strE2aEventDesc;
	}

	public void setM_strE2aEventDesc(String m_strE2aEventDesc) {
		this.m_strE2aEventDesc = m_strE2aEventDesc!=null ? m_strE2aEventDesc.toUpperCase() : m_strE2aEventDesc;
	}

	public Integer getE2aTabActiveIndex() {
		return e2aTabActiveIndex;
	}

	public void setE2aTabActiveIndex(Integer e2aTabActiveIndex) {
		this.e2aTabActiveIndex = e2aTabActiveIndex;
	}

	public String getM_strE2aEventType() {
		return m_strE2aEventType;
	}

	public void setM_strE2aEventType(String m_strE2aEventType) {
		this.m_strE2aEventType = m_strE2aEventType;
	}

	public EventDVO getM_selectedNewModelEvent() {
		return m_selectedNewModelEvent;
	}

	public void setM_selectedNewModelEvent(EventDVO m_selectedNewModelEvent) {
		this.m_selectedNewModelEvent = m_selectedNewModelEvent;
	}

	public EventDVO getM_selectedActualEvent() {
		return m_selectedActualEvent;
	}

	public void setM_selectedActualEvent(EventDVO m_selectedActualEvent) {
		this.m_selectedActualEvent = m_selectedActualEvent;
	}

	public String getM_strSelectedNmEventName() {
		return m_strSelectedNmEventName;
	}

	public void setM_strSelectedNmEventName(String m_strSelectedNmEventName) {
		this.m_strSelectedNmEventName = m_strSelectedNmEventName;
	}

	public String getM_strSelectedActEventName() {
		return m_strSelectedActEventName;
	}

	public void setM_strSelectedActEventName(String m_strSelectedActEventName) {
		this.m_strSelectedActEventName = m_strSelectedActEventName;
	}

	public List<RequestedApplicationDVO> getM_lViewCopyBOMList() {
		return m_lViewCopyBOMList;
	}

	public void setM_lViewCopyBOMList(List<RequestedApplicationDVO> viewCopyBOMList) {
		m_lViewCopyBOMList = viewCopyBOMList;
	}

	public RequestedApplicationDVO getM_ViewBomListDVO() {
		return m_ViewBomListDVO;
	}

	public void setM_ViewBomListDVO(RequestedApplicationDVO viewBomListDVO) {
		m_ViewBomListDVO = viewBomListDVO;
	}

	public EventDVO getM_actEventSelectedOnDbClk() {
		return m_actEventSelectedOnDbClk;
	}

	public void setM_actEventSelectedOnDbClk(EventDVO eventSelectedOnDbClk) {
		m_actEventSelectedOnDbClk = eventSelectedOnDbClk;
	}

	public EventDVO getM_nmEventSelectedOnDbClk() {
		return m_nmEventSelectedOnDbClk;
	}

	public void setM_nmEventSelectedOnDbClk(EventDVO eventSelectedOnDbClk) {
		m_nmEventSelectedOnDbClk = eventSelectedOnDbClk;
	}

	public List<EventDVO> getM_newModelEventList() {
		return m_newModelEventList;
	}

	public void setM_newModelEventList(List<EventDVO> modelEventList) {
		m_newModelEventList = modelEventList;
	}

	public List<EventDVO> getM_actualEventList() {
		return m_actualEventList;
	}

	public void setM_actualEventList(List<EventDVO> eventList) {
		m_actualEventList = eventList;
	}

	
	public List<RequestedApplicationDVO> getM_lRequestedApplSelectedDVOList() {
		return m_lRequestedApplSelectedDVOList;
	}

	public void setM_lRequestedApplSelectedDVOList(
			List<RequestedApplicationDVO> requestedApplSelectedDVOList) {
		m_lRequestedApplSelectedDVOList = requestedApplSelectedDVOList;
	}

	public List<RequestedApplicationDVO> getM_lAvailableProdVolRequestedApplList() {
		return m_lAvailableProdVolRequestedApplList;
	}

	public void setM_lAvailableProdVolRequestedApplList(
			List<RequestedApplicationDVO> availableProdVolRequestedApplList) {
		m_lAvailableProdVolRequestedApplList = availableProdVolRequestedApplList;
	}

	public List<RequestedApplicationDVO> getM_lProdVolRequestedApplSelectedDVOList() {
		return m_lProdVolRequestedApplSelectedDVOList;
	}

	public void setM_lProdVolRequestedApplSelectedDVOList(
			List<RequestedApplicationDVO> prodVolRequestedApplSelectedDVOList) {
		m_lProdVolRequestedApplSelectedDVOList = prodVolRequestedApplSelectedDVOList;
	}

	public List<RequestedApplicationDVO> getM_lAvailableProdVolRequestedApplListFltr() {
		return m_lAvailableProdVolRequestedApplListFltr;
	}

	public void setM_lAvailableProdVolRequestedApplListFltr(
			List<RequestedApplicationDVO> availableProdVolRequestedApplListFltr) {
		m_lAvailableProdVolRequestedApplListFltr = availableProdVolRequestedApplListFltr;
	}

	public List<RequestedApplicationDVO> getM_lRequestedApplToRemoveSelectedDVOList() {
		return m_lRequestedApplToRemoveSelectedDVOList;
	}

	public void setM_lRequestedApplToRemoveSelectedDVOList(
			List<RequestedApplicationDVO> requestedApplToRemoveSelectedDVOList) {
		m_lRequestedApplToRemoveSelectedDVOList = requestedApplToRemoveSelectedDVOList;

		if(null != m_lRequestedApplToRemoveSelectedDVOList && !m_lRequestedApplToRemoveSelectedDVOList.isEmpty())
		{
			m_RequestedApplFinalDVO = m_lRequestedApplToRemoveSelectedDVOList.get(0);
		}
		else
		{
			m_RequestedApplFinalDVO = null;
		}
	}

	public List<RequestedApplicationDVO> getM_lDuplicateMTOApplList() {
		return m_lDuplicateMTOApplList;
	}

	public void setM_lDuplicateMTOApplList(
			List<RequestedApplicationDVO> duplicateMTOApplList) {
		m_lDuplicateMTOApplList = duplicateMTOApplList;
	}

	public List<RequestedApplicationDVO> getM_lDuplicateMTOApplListFltr() {
		return m_lDuplicateMTOApplListFltr;
	}

	public void setM_lDuplicateMTOApplListFltr(
			List<RequestedApplicationDVO> duplicateMTOApplListFltr) {
		m_lDuplicateMTOApplListFltr = duplicateMTOApplListFltr;
	}

	public RequestedApplicationDVO getM_SelectedDuplicateMTOApplDVO() {
		return m_SelectedDuplicateMTOApplDVO;
	}

	public void setM_SelectedDuplicateMTOApplDVO(
			RequestedApplicationDVO selectedDuplicateMTOApplDVO) {
		m_SelectedDuplicateMTOApplDVO = selectedDuplicateMTOApplDVO;
	}

	public List<RequestedApplicationDVO> getM_lDuplicateMTOApplToRemoveSelectedDVOList() {
		return m_lDuplicateMTOApplToRemoveSelectedDVOList;
	}

	public void setM_lDuplicateMTOApplToRemoveSelectedDVOList(
			List<RequestedApplicationDVO> duplicateMTOApplToRemoveSelectedDVOList) {
		m_lDuplicateMTOApplToRemoveSelectedDVOList = duplicateMTOApplToRemoveSelectedDVOList;
	}

	public List<RequestedApplicationDVO> getM_lDuplicateMTOApplFinalToDeleteDVOList() {
		return m_lDuplicateMTOApplFinalToDeleteDVOList;
	}

	public void setM_lDuplicateMTOApplFinalToDeleteDVOList(
			List<RequestedApplicationDVO> duplicateMTOApplFinalToDeleteDVOList) {
		m_lDuplicateMTOApplFinalToDeleteDVOList = duplicateMTOApplFinalToDeleteDVOList;
	}

	public String getM_strRequestedApplOkApplyClicked() {
		return m_strRequestedApplOkApplyClicked;
	}

	public void setM_strRequestedApplOkApplyClicked(
			String requestedApplOkApplyClicked) {
		m_strRequestedApplOkApplyClicked = requestedApplOkApplyClicked;
	}

	public boolean isM_bFreezed() {
		return m_bFreezed;
	}

	public void setM_bFreezed(boolean freezed) {
		m_bFreezed = freezed;
	}

	public void setM_bnewmodel(boolean m_bnewmodel) {
		this.m_bnewmodel = m_bnewmodel;
	}

	public boolean isM_bnewmodel() {
		return m_bnewmodel;
	}

	public List<RequestedApplicationDVO> getM_lRequestedApplListFltr() {
		return m_lRequestedApplListFltr;
	}

	public void setM_lRequestedApplListFltr(
			List<RequestedApplicationDVO> requestedApplListFltr) {
		m_lRequestedApplListFltr = requestedApplListFltr;
	}

	public List<RequestedApplicationDVO> getM_lRequestedApplToDeleteSelectedDVOList() {
		return m_lRequestedApplToDeleteSelectedDVOList;
	}

	public void setM_lRequestedApplToDeleteSelectedDVOList(
			List<RequestedApplicationDVO> requestedApplToDeleteSelectedDVOList) {
		m_lRequestedApplToDeleteSelectedDVOList = requestedApplToDeleteSelectedDVOList;
		if(null != m_lRequestedApplToDeleteSelectedDVOList && !m_lRequestedApplToDeleteSelectedDVOList.isEmpty())
		{
			m_RequestedApplDetailsDVO = m_lRequestedApplToDeleteSelectedDVOList.get(0);
		}
		else
		{
			m_RequestedApplDetailsDVO = null;
		}
		
	}

	public String getM_strBeginDateOriginal() {
		return m_strBeginDateOriginal;
	}

	public void setM_strBeginDateOriginal(String beginDateOriginal) {
		m_strBeginDateOriginal = beginDateOriginal;
	}

	public String getM_strEndDateOriginal() {
		return m_strEndDateOriginal;
	}

	public void setM_strEndDateOriginal(String endDateOriginal) {
		m_strEndDateOriginal = endDateOriginal;
	}

	public boolean isM_bProdVolBtnClicked() {
		return m_bProdVolBtnClicked;
	}

	public void setM_bProdVolBtnClicked(boolean prodVolBtnClicked) {
		m_bProdVolBtnClicked = prodVolBtnClicked;
	}

	public boolean isM_bProdVolValidated() {
		return m_bProdVolValidated;
	}

	public void setM_bProdVolValidated(boolean prodVolValidated) {
		m_bProdVolValidated = prodVolValidated;
	}

	public String getM_strDailyCostLoadDate() {
		return m_strDailyCostLoadDate;
	}

	public void setM_strDailyCostLoadDate(String m_strDailyCostLoadDate) {
		this.m_strDailyCostLoadDate = m_strDailyCostLoadDate;
	}
	
	public String getM_strMassProdCIPSCompany() {
		return m_strMassProdCIPSCompany;
	}

	public void setM_strMassProdCIPSCompany(String massProdCIPSCompany) {
		m_strMassProdCIPSCompany = massProdCIPSCompany;
	}

	public HashMap getM_hmpMassProdIPSCompany() {
		return m_hmpMassProdIPSCompany;
	}

	public void setM_hmpMassProdIPSCompany(HashMap massProdIPSCompany) {
		m_hmpMassProdIPSCompany = massProdIPSCompany;
	}

	public boolean isM_bolIsIPSUser() {
		return m_bolIsIPSUser;
	}

	public void setM_bolIsIPSUser(boolean isIPSUser) {
		m_bolIsIPSUser = isIPSUser;
	}

	public String getM_strAvailableMonthlyEventsForIPS() {
		return m_strAvailableMonthlyEventsForIPS;
	}

	public void setM_strAvailableMonthlyEventsForIPS(
			String availableMonthlyEventsForIPS) {
		m_strAvailableMonthlyEventsForIPS = availableMonthlyEventsForIPS;
	}

	public HashMap getM_hmpAvailableMonthlyEventsForIPS() {
		return m_hmpAvailableMonthlyEventsForIPS;
	}

	public void setM_hmpAvailableMonthlyEventsForIPS(
			HashMap availableMonthlyEventsForIPS) {
		m_hmpAvailableMonthlyEventsForIPS = availableMonthlyEventsForIPS;
	}

	public String getM_strAvailableIPSEventsForIPS() {
		return m_strAvailableIPSEventsForIPS;
	}

	public void setM_strAvailableIPSEventsForIPS(String availableIPSEventsForIPS) {
		m_strAvailableIPSEventsForIPS = availableIPSEventsForIPS;
	}

	public HashMap getM_hmpAvailableIPSEventsForIPS() {
		return m_hmpAvailableIPSEventsForIPS;
	}

	public void setM_hmpAvailableIPSEventsForIPS(HashMap availableIPSEventsForIPS) {
		m_hmpAvailableIPSEventsForIPS = availableIPSEventsForIPS;
	}
	
	public void setM_strIPSCompany(String m_strIPSCompany) {
		this.m_strIPSCompany = m_strIPSCompany;
	}

	public String getM_strIPSCompany() {
		return m_strIPSCompany;
	}

	public void setM_hmapAvailableMPCBudgetEventsDtls(
			LinkedHashMap m_hmapAvailableMPCBudgetEventsDtls) {
		this.m_hmapAvailableIPSBudgetEventsDtls = m_hmapAvailableMPCBudgetEventsDtls;
	}

	public LinkedHashMap getM_hmapAvailableMPCBudgetEventsDtls() {
		return m_hmapAvailableIPSBudgetEventsDtls;
	}

	public void setM_hmapAvailableIPSBudgetEvents(
			LinkedHashMap m_hmapAvailableIPSBudgetEvents) {
		this.m_hmapAvailableIPSBudgetEvents = m_hmapAvailableIPSBudgetEvents;
	}

	public LinkedHashMap getM_hmapAvailableIPSBudgetEvents() {
		return m_hmapAvailableIPSBudgetEvents;
	}

	public void setM_strAvailableIPSBudgetEvents(
			String m_strAvailableIPSBudgetEvents) {
		this.m_strAvailableIPSBudgetEvents = m_strAvailableIPSBudgetEvents;
	}

	public String getM_strAvailableIPSBudgetEvents() {
		return m_strAvailableIPSBudgetEvents;
	}

	public void setIpsCompanyList(List<String> ipsCompanyList) {
		this.ipsCompanyList = ipsCompanyList;
	}

	public List<String> getIpsCompanyList() {
		return ipsCompanyList;
	}

	public String getMandatoryIPS() {
		return mandatoryIPS;
	}

	public void setMandatoryIPS(String mandatoryIPS) {
		this.mandatoryIPS = mandatoryIPS;
	}

}
