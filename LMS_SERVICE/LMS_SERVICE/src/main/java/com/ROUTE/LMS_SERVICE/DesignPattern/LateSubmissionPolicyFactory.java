package com.ROUTE.LMS_SERVICE.DesignPattern;

import com.ROUTE.LMS_SERVICE.Enums.LatePolicy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class LateSubmissionPolicyFactory {
 private final   Map<LatePolicy, LateSubmissionPolicy> policyMap;

    public LateSubmissionPolicyFactory (
            @Qualifier("rejectLatePolicy")
            LateSubmissionPolicy rejectLatePolicy,
            @Qualifier("fixedPenaltyPolicy")
            LateSubmissionPolicy fixedPenaltyPolicy
    ) {

        this.policyMap =Map.of(
                LatePolicy.REJECT_LATE,rejectLatePolicy
                ,LatePolicy.FIXED_PENALTY,fixedPenaltyPolicy

        );



    }


    public LateSubmissionPolicy getLatePolicy(LatePolicy latePolicy) {
        return policyMap.get(latePolicy);
    }
}
