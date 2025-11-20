package com.zybooks.veteranservices.repo;

import android.content.Context;

import com.zybooks.veteranservices.model.InfoDesc;
import com.zybooks.veteranservices.model.InfoSubject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class InfoRepository {

    private static InfoRepository mInfoRepo;
    private final List<InfoSubject> mSubjectList;
    private final HashMap<Long, List<InfoDesc>> mInfoMap;

    // Singleton
    public static InfoRepository getInstance(Context context) {
        if (mInfoRepo == null) {
            mInfoRepo = new InfoRepository(context);
        }
        return mInfoRepo;
    }

    private InfoRepository(Context context) {
        mSubjectList = new ArrayList<>();
        mInfoMap = new HashMap<>();
        addStarterData();
    }

    // Create a InfoDesc object
    private InfoDesc createInfoDesc(long id, String name, String info,
                                    String email, String phone, long subjectId) {

        InfoDesc infoDesc = new InfoDesc();

        infoDesc.setId(id);
        infoDesc.setText(name);
        // NOTE: The 'info' parameter will now contain HTML for links where necessary.
        infoDesc.setAnswer(info);
        infoDesc.setEmail(email);
        infoDesc.setPhone(phone);
        infoDesc.setSubjectId(subjectId);

        return infoDesc;
    }

    // Add subject + create its mapping list
    private void addInfoSubject(InfoSubject subject) {
        mSubjectList.add(subject);
        mInfoMap.put(subject.getId(), new ArrayList<>());
    }

    // Add InfoDesc to map
    public void addInfo(InfoDesc infoDesc) {
        List<InfoDesc> infoList = mInfoMap.get(infoDesc.getSubjectId());
        if (infoList != null) {
            infoList.add(infoDesc);
        }
    }

    // Get all info descriptions (Used by ViewModel)
    public List<InfoDesc> getInfoDescriptions() {
        List<InfoDesc> allInfo = new ArrayList<>();
        for (List<InfoDesc> infoList : mInfoMap.values()) {
            allInfo.addAll(infoList);
        }
        return allInfo;
    }

    // Get one info description (Used by DetailActivity)
    public InfoDesc getInfo(long infoId) {
        for (List<InfoDesc> infoList : mInfoMap.values()) {
            for (InfoDesc infoDesc : infoList) {
                if (infoDesc.getId() == infoId) {
                    return infoDesc;
                }
            }
        }
        return null;
    }

    // Subjects list
    public List<InfoSubject> getSubjects() {
        return mSubjectList;
    }

    // Return a single subject
    public InfoSubject getSubject(long subjectId) {
        for (InfoSubject subject : mSubjectList) {
            if (subject.getId() == subjectId) {
                return subject;
            }
        }
        return null;
    }

    // Populate starter data
    private void addStarterData() {
        long nextId = 1;

        // 1. State of Texas Benefits
        InfoSubject texasBenefits = new InfoSubject("State of Texas Benefits");
        texasBenefits.setId(nextId++);
        addInfoSubject(texasBenefits);

        // This text contains HTML <a> tags for the external links
        String hazelwoodText = "The State of Texas honors its Active Duty Military and Veterans. " +
                "To see if you qualify for one of the benefits listed below, visit " +
                "<a href=\"https://www.collegeforalltexans.com/military\">College for All Texans/Military</a>. " +
                "<br/><br/>" +
                "**Benefits Listed:**<br/>" +
                "Tuition for Texans in the Military<br/>" +
                "Tuition for Non-Texans in the Military<br/>" +
                "Refunds for Students Called Into Active Duty<br/>" +
                "Changing Permanent Residence to Texas<br/>" +
                "Hazlewood Exemptions for Texas Veterans<br/>" +
                "Hazlewood Exemption Legacy<br/>" +
                "Hazlewood Exemption Dependents<br/>" +
                "<br/>" +
                "New students wanting to use the Hazlewood Exemption - For information about the Hazlewood Exemption for Texas Veterans and/or their dependents, visit the Texas Veterans Commission " +
                "<a href=\"https://www.tvc.texas.gov/education/hazlewood/\">Hazlewood webpage</a>. " +
                "You can download the Hazlewood application, Continuation Application, or Legacy Revocation Form from our A&M-Texarkana Veterans Forms page. " +
                "<br/><br/>" +
                "To validate eligibility for the Hazlewood Exemption, visit the A&M-Texarkana Veteran Services Center in Building of Academic & Student Services, Suite 132. Be sure to bring your (or the Veterans) DD214, Member 2 or 4, version with you. This document is required to make the appropriate determination. Applications are submitted to the Veterans Center Services. You may also contact us at veterans@tamut.edu or 903-334-6602. " +
                "<br/><br/>" +
                "The Hazlewood Exemption allows the university to exempt the tuition and fees associated with course work. Not covered by the Exemption are books, supplies, dorm fees, meal plan fees, and parking permits. To be covered by the exemption, the fee must be considered a mandatory fee and all other students must be required to pay the fee. There are some Exam fees for our Education programs that also cannot be exempted using the Hazlewood Exemption. " +
                "<br/><br/>" +
                "For other programs and services for Veterans provided by the Texas Veterans Commission: " +
                "<a href=\"https://www.tvc.texas.gov\">Texas Veterans Commission</a>";

        InfoDesc hazelWood = createInfoDesc(nextId++, "HazleWood", hazelwoodText,
                "veterans@tamut.edu", "9033346602", texasBenefits.getId());
        addInfo(hazelWood);

        // 2. Financial Aid with Benefits
        InfoSubject FinancialAid = new InfoSubject("Financial Aid with Benefits");
        FinancialAid.setId(nextId++);
        addInfoSubject(FinancialAid);

        String financialAidText = "Financial aid can be used concurrently with VA and State of Texas veteran education benefits, as well as DOD Tuition Assistance. The Veteran Services Center staff is prepared to assist you in navigating the process in applying for financial aid. One-on-one assistance is available, both, in the Veteran Services Center and the Financial Aid Office to help you understand the various types of aid potentially available to help you finance your education. Visit our " +
                "<a href=\"https://www.tamut.edu/Admissions/Financial-Aid/index.html\">Financial Aid webpage</a> for detailed information." +
                "<br/><br/>" +
                "In order to receive financial aid, all students must:" +
                "<ul>" +
                "<li>Compete the Free Application for Federal Student Aid (<a href=\"https://www.studentaid.gov\">www.studentaid.gov</a>) and list Texas A&M University Texarkana (school code 031703) on their FAFSA®.</li>" +
                "<li>All students will need a FSA ID (<a href=\"https://www.studentaid.gov\">www.studentaid.gov</a>) to complete a FAFSA®. For eligibility requirements, please click <a href=\"https://studentaid.gov/understand-aid/eligibility\">here</a>.</li>" +
                "<li>For the upcoming school year (fall term through summer term), the FAFSA® opens on **October 1st** so students should aim to complete the FAFSA® as soon as possible after this date.</li>" +
                "<li>To be considered for the maximum opportunity for various types of grants and other aid, students need to complete the FAFSA® and submit all required financial aid documents for the award year by the Priority Deadline, **January 15th**.</li>" +
                "<li>Once you have submitted your FAFSA®, review your ACE Mail frequently as any additional requirements/information needed by the Financial Aid Office to complete the processing of your application will be sent to you via email.</li>" +
                "</ul>" +
                "<br/>" +
                "**Estimating Cost of Attendance:**" +
                "<br/>" +
                "The following websites can also help you determine an estimate cost of attending Texas A&M University-Texarkana:" +
                "<ul>" +
                "<li>The <a href=\"https://collegescorecard.ed.gov/\">College Scorecard</a>: a consumer tool and resource to assist prospective students and their families as they evaluate options in selecting a school.</li>" +
                "<li>The <a href=\"https://nces.ed.gov/collegenavigator/\">College Navigator</a>: a consumer tool that provides school information to include tuition and fees, retention and graduation rates, use of financial aid, student loan default rates and features a cost calculator and school comparison tool.</li>" +
                "<li>The <a href=\"https://www.consumerfinance.gov/paying-for-college/\">\"Paying For College\" webpage</a>: can be used by prospective students to enter the names of up to three schools and receive detailed financial information on each one and to enter actual financial aid award information.</li>" +
                "</ul>" +
                "**Financial Aid Shopping Sheet:** (Note: This section is under construction) The Financial Aid Shopping Sheets below are an example of the Shopping Sheet that will be customized for you, once you are accepted to A&M-Texarkana, based on the information you submit on your FAFSA®. The cost of attendance figures are based on Texas A&M University-Texarkana 2017-2018 cost of attendance data and the financial aid award figures are average awards provided to students. The Shopping Sheets do not reflect any VA benefits since the amount received is dependent upon the benefit being used. You can use the VA’s <a href=\"https://www.va.gov/gi-bill-comparison-tool/\">GI Bill® Benefits Comparison Tool</a> to determine the best VA benefit for you.";

        InfoDesc Aid = createInfoDesc(nextId++, "Financial Aid with Benefits", financialAidText,
                "veterans@tamut.edu", "9033346602", FinancialAid.getId());
        addInfo(Aid);

        // 3. VA Education Benefits
        InfoSubject VaBenefits = new InfoSubject("VA Education Benefits");
        VaBenefits.setId(nextId++);
        addInfoSubject(VaBenefits);

        // --- FULL VA EDUCATION BENEFITS TEXT ---
        String vaBenefitsText = "To calculate your VA benefits while attending and to research approved programs, visit the " +
                "<a href=\"https://www.va.gov/gi-bill-comparison-tool/\">VA GI Bill® Comparison Tool website</a>." +
                "<br/><br/>" +
                "Chapter 33 military housing allowance is calculated on the Zip Code of the university (75503) at E-5 with Dependents. To obtain the current rate, use the " +
                "<a href=\"https://www.defensetravel.dod.mil/site/bahCalc.cfm\">BAH Calculator</a>. Chapter 33 students who are enrolled less than full-time or only in distance courses will receive a prorated amount. Additionally, it is important to note that Chapter 33 students must be enrolled in greater than half time to receive the housing allowance." +
                "<br/><br/>" +
                "A&M-Texarkana is a " +
                "<a href=\"https://www.va.gov/education/about-gi-bill-benefits/post-9-11/yellow-ribbon-program/\">VA Yellow Ribbon School</a>. If you are classified as a nonresident student and are not a “covered individual” per the Choice Act 2104, you may be eligible to participate in the Yellow Ribbon Program. Contact the Veteran Services Center to determine eligibility and request use of the Yellow Ribbon program." +
                "<br/><br/>" +
                "**Veterans Access, Choice, and Accountability Act of 214 (Choice Act):**" +
                "<br/>" +
                "Texas A&M-Texarkana is compliant with all requirements of Section 702 of the Choice Act. This section requires VA to disapprove programs of education for payment of benefits under the Post-9/11 GI Bill® and Montgomery GI Bill®-Active Duty at public institutions of higher learning if the schools charge “covered individuals” tuition and fees in excess of the rate for resident students for the terms beginning after July 1, 2017." +
                "<br/>" +
                "A **Covered Individual** is defined in the Choice Act as:" +
                "<ul>" +
                "<li>A Veteran who lives in the state in which the institution of higher learning is located (regardless of his/her formal state of residence) and enrolls in the school after discharge from a period of active duty service of 90 days or more.</li>" +
                "<li>A spouse or child using transferred benefits who lives in the state in which the institution of higher learning is located (regardless or his/ her formal state of residence) and enrolls in the school after the transferor’s discharge from a period of active duty service of 90 days or more.</li>" +
                "<li>A spouse or child using benefits under the Marine Gunnery Sergeant John David Fry Scholarship who lives in the state in which the institution of higher learning is located (regardless of his/her formal state of residence) and enrolls in the school within three years of the Service member’s death in the line of duty following a period of active duty service of 90 days or more.</li>" +
                "</ul>" +
                "Individuals who initially meet the requirements above will maintain “covered individual” status as long as they remain continuously enrolled at the institution of higher learning, even if they are outside the three year window or enroll in multiple programs. A&M-Texarkana will require the student to seek Texas resident status after they have been residing in the state for one year. For more information on the Choice Act, visit the VA Education and Training website " +
                "<a href=\"https://www.va.gov/education/eligibility/choice-act/\">Choice Act website</a>." +
                "<br/><br/>" +
                "**New Student & Dependents**" +
                "<br/>" +
                "For those receiving certain VA benefits or whose VA benefits are exhausted, you may qualify for State of Texas military benefits. Please click the **State link in the left menu** for more information." +
                "<br/>" +
                "Federal and state financial aid benefits and scholarships may also be available to those who qualify. For more information, visit <a href=\"https://www.tamut.edu/Admissions/Financial-Aid/index.html\">the Financial Aid webpage</a> or email **finaid@tamut.edu**.";

        InfoDesc VaBen = createInfoDesc(nextId++, "VA Education Benefits", vaBenefitsText,
                "veterans@tamut.edu", "9033346602", VaBenefits.getId());
        addInfo(VaBen);
        // --- END FULL VA EDUCATION BENEFITS TEXT ---

        // 4. DOD Tuition Assistance
        InfoSubject DodInfo = new InfoSubject("DOD Tuition Assistance");
        DodInfo.setId(nextId++);
        addInfoSubject(DodInfo);

        // --- ADDED DOD TUITION ASSISTANCE CONTENT ---
        String dodTaText = "Texas A&M University-Texarkana proudly supports all military service members using Department of Defense (DOD) Tuition Assistance (TA). " +
                "TA is a benefit paid to eligible members of the Army, Navy, Marines, Air Force, and Coast Guard. " +
                "Each service has its own criteria for eligibility, application process, and limits on TA funding." +
                "<br/><br/>" +
                "**Key Requirements:**" +
                "<ul>" +
                "<li>Service members must seek approval from their Educational Services Officer (ESO) or counselor **prior to enrolling** in courses.</li>" +
                "<li>Tuition Assistance is generally limited to $250 per semester hour and $4,500 per fiscal year.</li>" +
                "<li>The service member is responsible for any tuition and fees not covered by TA.</li>" +
                "</ul>" +
                "For specific application forms and procedures, please contact your respective branch's educational office or the A&M-Texarkana Veteran Services Center.";

        InfoDesc DodBen = createInfoDesc(nextId++, "DOD Tuition Assistance", dodTaText,
                "veterans@tamut.edu", "9033346602", DodInfo.getId());
        addInfo(DodBen);
        // --- END ADDED DOD TUITION ASSISTANCE CONTENT ---





        // 6. SALUTE Veterans National Honor Society
        InfoSubject saluteInfo = new InfoSubject("SALUTE Veterans National Honor Society");
        saluteInfo.setId(nextId++);
        addInfoSubject(saluteInfo);

        String detailedSaluteText = "Welcome to the homepage for the A&M-Texarkana chapter of **SALUTE Veterans National Honor Society**, the only national honor society exclusive to student veterans, active military students, guard, or reservists." +
                "SALUTE is designed to recognize the academic accomplishments of active military and student veterans on our campus. Candidates who meet membership eligibility criteria can apply at any time during their undergraduate or graduate programs, provided they have an institutional GPA for evaluation." +
                "<br/><br/>" +
                "**Chapter Contact**<br/>" +
                "**SALUTE Director:** Mr. Robert Hernandez<br/>" +
                "903.223.3167, BASS 132C<br/>" +
                "Email: <a href=\"mailto:rhernandez@tamut.edu\">rhernandez@tamut.edu</a>" +
                "<br/><br/>" +
                "**National Office**<br/>" +
                "SALUTE Veterans National Honor Society Headquarters<br/>" +
                "Colorado State University, 1063 Campus Delivery, Fort Collins, Colorado 80526-1063<br/>" +
                "Website: <a href=\"http://salute.colostate.edu/\">http://salute.colostate.edu/</a>" +
                "<br/><br/>" +
                "### Membership Eligibility Criteria" +
                "<br/>" +
                "**Undergraduate Students**<br/>" +
                "All undergraduate students selected for induction must meet the following criteria:" +
                "<ul>" +
                "<li>Be currently enrolled and have a minimum of **12 course credits**.</li>" +
                "<li>Qualify as a military/veteran student (DD-214 Member 2 or higher showing honorable discharge, or current military orders).</li>" +
                "<li>Possess a cumulative GPA at A&M-Texarkana according to the tiers listed below (GPA cannot be rounded):" +
                "<ul>" +
                "<li>**Alpha Tier GPA:** 3.75 – 4.00</li>" +
                "<li>**Bravo Tier GPA:** 3.50 – 3.74</li>" +
                "<li>**Charlie Tier GPA:** 3.25 – 3.49</li>" +
                "<li>**Delta Tier GPA:** 3.00 – 3.24</li>" +
                "</ul>" +
                "</li>" +
                "<li>Have served or currently be serving in the military, National Guard, or reserves (must be honorably discharged if no longer serving).</li>" +
                "<li>Maintain the highest ethical standards (be in “good standing” as a student).</li>" +
                "</ul>" +
                "**Graduate Students**<br/>" +
                "Inducted graduate students will be classified as **SALUTE Gold Members**." +
                "<ul>" +
                "<li>Must have completed **9 semester/quarter hours** of graduate work or the equivalent.</li>" +
                "<li>Must have at least a **3.5 cumulative GPA** (no tier levels).</li>" +
                "<li>Must also abide by criteria 2, 4, and 5 for undergraduate students.</li>" +
                "</ul>" +
                "**Upward Mobility**<br/>" +
                "Undergraduate members are encouraged to move up to the next higher tier level as their GPA increases. Visit the <a href=\"http://salute.colostate.edu/join\">SALUTE national homepage</a> for access to the Tier Appeal Petition Form and payment portal." +
                "<br/><br/>" +
                "### Member Benefits" +
                "<ul>" +
                "<li>Invitation to participate in the annual induction ceremony (December and May).</li>" +
                "<li>Membership certificate and pin.</li>" +
                "<li>Official membership status for résumés and applications.</li>" +
                "<li>Eligibility to apply for **SALUTE National Headquarters scholarship funding**.</li>" +
                "</ul>" +
                "**Induction Ceremonies:**" +
                "<ul>" +
                "<li>**December ceremony** (for candidates accepted from May 15 to December 10)</li>" +
                "<li>**May ceremony** (candidates accepted from December 11 to May 14)</li>" +
                "</ul>" +
                "### Becoming a Member Process" +
                "Qualifying candidates may begin the membership process at any time during the academic year (admittance takes approximately 30 days)." +
                "<ul>" +
                "<li>Submit the **membership application** and DD-214/military orders to the SALUTE Director (if not already on file in the TAMUT Veteran Services Center).</li>" +
                "<li>The SALUTE Director will verify your GPA tier after reviewing your unofficial transcript and contact you via email for acceptance or appeal.</li>" +
                "<li>Once the GPA tier is finalized and acknowledged, submit a **$50.00 lifetime membership fee** (cash or check payable to Student Veterans Association) to the SALUTE Director.</li>" +
                "<li>The SALUTE Director will submit the inductee list to the national office and send an invitation for the next scheduled ceremony.</li>" +
                "</ul>";

        InfoDesc salute = createInfoDesc(nextId++, "SALUTE Veterans National Honor Society Details",
                detailedSaluteText,
                "veterans@tamut.edu", "9033346602", saluteInfo.getId());
        addInfo(salute);


    }
}