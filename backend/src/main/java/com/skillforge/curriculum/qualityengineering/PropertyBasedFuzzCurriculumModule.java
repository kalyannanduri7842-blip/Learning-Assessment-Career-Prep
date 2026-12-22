package com.skillforge.curriculum.qualityengineering;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PropertyBasedFuzzCurriculumModule {

    public record PropertyBasedFuzzScenarioSpec(
        String scenarioKey,
        String subDomainTag,
        String complexityTarget,
        String companyTrack,
        int timeBudgetMs,
        int difficultyRank,
        double masteryWeight,
        double passFloorScore,
        String diagnosticFocus
    ) {}

    public record PropertyBasedFuzzEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<PropertyBasedFuzzScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, PropertyBasedFuzzScenarioSpec> registryIndex = new LinkedHashMap<>();

    public PropertyBasedFuzzCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<PropertyBasedFuzzScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public PropertyBasedFuzzEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<PropertyBasedFuzzScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new PropertyBasedFuzzEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<PropertyBasedFuzzScenarioSpec> loadPhaseOneEntries() {
        List<PropertyBasedFuzzScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_001",
            "shrink_minimal_case_edgeboundary",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            33,
            2,
            1.15,
            96.0,
            "PropertyBasedFuzzEdgeBoundary_shrink_minimal_case_Probe_001"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_002",
            "idempotent_roundtrip_faultrecovery",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            65,
            3,
            1.3,
            91.7,
            "PropertyBasedFuzzFaultRecovery_idempotent_roundtrip_Probe_002"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_003",
            "model_state_machine_shardrebalance",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            103,
            4,
            1.45,
            87.0,
            "PropertyBasedFuzzShardRebalance_model_state_machine_Probe_003"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_004",
            "invariant_precheck_lockcontention",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            145,
            5,
            1.6,
            81.1,
            "PropertyBasedFuzzLockContention_invariant_precheck_Probe_004"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_005",
            "coverage_guided_invariantaudit",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            215,
            1,
            1.75,
            72.4,
            "PropertyBasedFuzzInvariantAudit_coverage_guided_Probe_005"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_006",
            "shrink_minimal_case_failoverdrill",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            45,
            2,
            1.9,
            91.0,
            "PropertyBasedFuzzFailoverDrill_shrink_minimal_case_Probe_006"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_007",
            "idempotent_roundtrip_productiontrace",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            63,
            3,
            2.05,
            96.0,
            "PropertyBasedFuzzProductionTrace_idempotent_roundtrip_Probe_007"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_008",
            "model_state_machine_baseline",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            95,
            4,
            2.2,
            93.1,
            "PropertyBasedFuzzBaseline_model_state_machine_Probe_008"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_009",
            "invariant_precheck_streamingload",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            133,
            5,
            1.0,
            88.4,
            "PropertyBasedFuzzStreamingLoad_invariant_precheck_Probe_009"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_010",
            "coverage_guided_scaleout",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            175,
            1,
            1.15,
            82.5,
            "PropertyBasedFuzzScaleOut_coverage_guided_Probe_010"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_011",
            "shrink_minimal_case_latencybudget",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            245,
            2,
            1.3,
            73.8,
            "PropertyBasedFuzzLatencyBudget_shrink_minimal_case_Probe_011"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_012",
            "idempotent_roundtrip_memoryceiling",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            75,
            3,
            1.45,
            92.4,
            "PropertyBasedFuzzMemoryCeiling_idempotent_roundtrip_Probe_012"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_013",
            "model_state_machine_regressioncheck",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            93,
            4,
            1.6,
            89.4,
            "PropertyBasedFuzzRegressionCheck_model_state_machine_Probe_013"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_014",
            "invariant_precheck_zerodowntime",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            125,
            5,
            1.75,
            94.5,
            "PropertyBasedFuzzZeroDowntime_invariant_precheck_Probe_014"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_015",
            "coverage_guided_staffreview",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            163,
            1,
            1.9,
            89.8,
            "PropertyBasedFuzzStaffReview_coverage_guided_Probe_015"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_016",
            "shrink_minimal_case_edgeboundary",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            205,
            2,
            2.05,
            83.9,
            "PropertyBasedFuzzEdgeBoundary_shrink_minimal_case_Probe_016"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_017",
            "idempotent_roundtrip_faultrecovery",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            190,
            3,
            2.2,
            75.2,
            "PropertyBasedFuzzFaultRecovery_idempotent_roundtrip_Probe_017"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_018",
            "model_state_machine_shardrebalance",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            20,
            4,
            1.0,
            93.8,
            "PropertyBasedFuzzShardRebalance_model_state_machine_Probe_018"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_019",
            "invariant_precheck_lockcontention",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            38,
            5,
            1.15,
            90.8,
            "PropertyBasedFuzzLockContention_invariant_precheck_Probe_019"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_020",
            "coverage_guided_invariantaudit",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            70,
            1,
            1.3,
            86.1,
            "PropertyBasedFuzzInvariantAudit_coverage_guided_Probe_020"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_021",
            "shrink_minimal_case_failoverdrill",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            108,
            2,
            1.45,
            91.2,
            "PropertyBasedFuzzFailoverDrill_shrink_minimal_case_Probe_021"
        ));
        return batch;
    }

    private static List<PropertyBasedFuzzScenarioSpec> loadPhaseTwoEntries() {
        List<PropertyBasedFuzzScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_022",
            "idempotent_roundtrip_lockcontention",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "FinTechLedger_PropertyBasedFuzz",
            215,
            3,
            1.6,
            78.0,
            "PropertyBasedFuzzLockContention_idempotent_roundtrip_Probe_022"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_023",
            "model_state_machine_invariantaudit",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "EdgeSecurity_PropertyBasedFuzz",
            45,
            4,
            1.75,
            96.0,
            "PropertyBasedFuzzInvariantAudit_model_state_machine_Probe_023"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_024",
            "invariant_precheck_failoverdrill",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "CorePlatform_PropertyBasedFuzz",
            63,
            5,
            1.9,
            93.6,
            "PropertyBasedFuzzFailoverDrill_invariant_precheck_Probe_024"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_025",
            "coverage_guided_productiontrace",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "AutonomousML_PropertyBasedFuzz",
            95,
            1,
            2.05,
            88.9,
            "PropertyBasedFuzzProductionTrace_coverage_guided_Probe_025"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_026",
            "shrink_minimal_case_baseline",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "StreamIngest_PropertyBasedFuzz",
            133,
            2,
            2.2,
            84.2,
            "PropertyBasedFuzzBaseline_shrink_minimal_case_Probe_026"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_027",
            "idempotent_roundtrip_streamingload",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "FinTechLedger_PropertyBasedFuzz",
            175,
            3,
            1.0,
            78.3,
            "PropertyBasedFuzzStreamingLoad_idempotent_roundtrip_Probe_027"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_028",
            "model_state_machine_scaleout",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "EdgeSecurity_PropertyBasedFuzz",
            245,
            4,
            1.15,
            79.4,
            "PropertyBasedFuzzScaleOut_model_state_machine_Probe_028"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_029",
            "invariant_precheck_latencybudget",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "CorePlatform_PropertyBasedFuzz",
            75,
            5,
            1.3,
            96.0,
            "PropertyBasedFuzzLatencyBudget_invariant_precheck_Probe_029"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_030",
            "coverage_guided_memoryceiling",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "AutonomousML_PropertyBasedFuzz",
            93,
            1,
            1.45,
            95.0,
            "PropertyBasedFuzzMemoryCeiling_coverage_guided_Probe_030"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_031",
            "shrink_minimal_case_regressioncheck",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "StreamIngest_PropertyBasedFuzz",
            125,
            2,
            1.6,
            90.3,
            "PropertyBasedFuzzRegressionCheck_shrink_minimal_case_Probe_031"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_032",
            "idempotent_roundtrip_zerodowntime",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "FinTechLedger_PropertyBasedFuzz",
            163,
            3,
            1.75,
            85.6,
            "PropertyBasedFuzzZeroDowntime_idempotent_roundtrip_Probe_032"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_033",
            "model_state_machine_staffreview",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "EdgeSecurity_PropertyBasedFuzz",
            205,
            4,
            1.9,
            79.7,
            "PropertyBasedFuzzStaffReview_model_state_machine_Probe_033"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_034",
            "invariant_precheck_edgeboundary",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "CorePlatform_PropertyBasedFuzz",
            190,
            5,
            2.05,
            71.0,
            "PropertyBasedFuzzEdgeBoundary_invariant_precheck_Probe_034"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_035",
            "coverage_guided_faultrecovery",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "AutonomousML_PropertyBasedFuzz",
            20,
            1,
            2.2,
            96.0,
            "PropertyBasedFuzzFaultRecovery_coverage_guided_Probe_035"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_036",
            "shrink_minimal_case_shardrebalance",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "StreamIngest_PropertyBasedFuzz",
            38,
            2,
            1.0,
            96.0,
            "PropertyBasedFuzzShardRebalance_shrink_minimal_case_Probe_036"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_037",
            "idempotent_roundtrip_lockcontention",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "FinTechLedger_PropertyBasedFuzz",
            70,
            3,
            1.15,
            91.7,
            "PropertyBasedFuzzLockContention_idempotent_roundtrip_Probe_037"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_038",
            "model_state_machine_invariantaudit",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "EdgeSecurity_PropertyBasedFuzz",
            108,
            4,
            1.3,
            87.0,
            "PropertyBasedFuzzInvariantAudit_model_state_machine_Probe_038"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_039",
            "invariant_precheck_failoverdrill",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "CorePlatform_PropertyBasedFuzz",
            150,
            5,
            1.45,
            81.1,
            "PropertyBasedFuzzFailoverDrill_invariant_precheck_Probe_039"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_040",
            "coverage_guided_productiontrace",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "AutonomousML_PropertyBasedFuzz",
            220,
            1,
            1.6,
            72.4,
            "PropertyBasedFuzzProductionTrace_coverage_guided_Probe_040"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_041",
            "shrink_minimal_case_baseline",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "StreamIngest_PropertyBasedFuzz",
            50,
            2,
            1.75,
            91.0,
            "PropertyBasedFuzzBaseline_shrink_minimal_case_Probe_041"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_042",
            "idempotent_roundtrip_streamingload",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "FinTechLedger_PropertyBasedFuzz",
            68,
            3,
            1.9,
            96.0,
            "PropertyBasedFuzzStreamingLoad_idempotent_roundtrip_Probe_042"
        ));
        return batch;
    }

    private static List<PropertyBasedFuzzScenarioSpec> loadPhaseThreeEntries() {
        List<PropertyBasedFuzzScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_043",
            "model_state_machine_productiontrace",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            133,
            4,
            2.05,
            89.8,
            "PropertyBasedFuzzProductionTrace_model_state_machine_Probe_043"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_044",
            "invariant_precheck_baseline",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            175,
            5,
            2.2,
            83.9,
            "PropertyBasedFuzzBaseline_invariant_precheck_Probe_044"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_045",
            "coverage_guided_streamingload",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            245,
            1,
            1.0,
            75.2,
            "PropertyBasedFuzzStreamingLoad_coverage_guided_Probe_045"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_046",
            "shrink_minimal_case_scaleout",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            75,
            2,
            1.15,
            93.8,
            "PropertyBasedFuzzScaleOut_shrink_minimal_case_Probe_046"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_047",
            "idempotent_roundtrip_latencybudget",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            93,
            3,
            1.3,
            90.8,
            "PropertyBasedFuzzLatencyBudget_idempotent_roundtrip_Probe_047"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_048",
            "model_state_machine_memoryceiling",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            125,
            4,
            1.45,
            86.1,
            "PropertyBasedFuzzMemoryCeiling_model_state_machine_Probe_048"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_049",
            "invariant_precheck_regressioncheck",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            163,
            5,
            1.6,
            91.2,
            "PropertyBasedFuzzRegressionCheck_invariant_precheck_Probe_049"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_050",
            "coverage_guided_zerodowntime",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            205,
            1,
            1.75,
            85.3,
            "PropertyBasedFuzzZeroDowntime_coverage_guided_Probe_050"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_051",
            "shrink_minimal_case_staffreview",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            190,
            2,
            1.9,
            76.6,
            "PropertyBasedFuzzStaffReview_shrink_minimal_case_Probe_051"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_052",
            "idempotent_roundtrip_edgeboundary",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            20,
            3,
            2.05,
            95.2,
            "PropertyBasedFuzzEdgeBoundary_idempotent_roundtrip_Probe_052"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_053",
            "model_state_machine_faultrecovery",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            38,
            4,
            2.2,
            92.2,
            "PropertyBasedFuzzFaultRecovery_model_state_machine_Probe_053"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_054",
            "invariant_precheck_shardrebalance",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            70,
            5,
            1.0,
            87.5,
            "PropertyBasedFuzzShardRebalance_invariant_precheck_Probe_054"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_055",
            "coverage_guided_lockcontention",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            108,
            1,
            1.15,
            82.8,
            "PropertyBasedFuzzLockContention_coverage_guided_Probe_055"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_056",
            "shrink_minimal_case_invariantaudit",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            150,
            2,
            1.3,
            86.7,
            "PropertyBasedFuzzInvariantAudit_shrink_minimal_case_Probe_056"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_057",
            "idempotent_roundtrip_failoverdrill",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            220,
            3,
            1.45,
            78.0,
            "PropertyBasedFuzzFailoverDrill_idempotent_roundtrip_Probe_057"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_058",
            "model_state_machine_productiontrace",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            50,
            4,
            1.6,
            96.0,
            "PropertyBasedFuzzProductionTrace_model_state_machine_Probe_058"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_059",
            "invariant_precheck_baseline",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            68,
            5,
            1.75,
            93.6,
            "PropertyBasedFuzzBaseline_invariant_precheck_Probe_059"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_060",
            "coverage_guided_streamingload",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            100,
            1,
            1.9,
            88.9,
            "PropertyBasedFuzzStreamingLoad_coverage_guided_Probe_060"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_061",
            "shrink_minimal_case_scaleout",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            138,
            2,
            2.05,
            84.2,
            "PropertyBasedFuzzScaleOut_shrink_minimal_case_Probe_061"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_062",
            "idempotent_roundtrip_latencybudget",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            180,
            3,
            2.2,
            78.3,
            "PropertyBasedFuzzLatencyBudget_idempotent_roundtrip_Probe_062"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_063",
            "model_state_machine_memoryceiling",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            250,
            4,
            1.0,
            79.4,
            "PropertyBasedFuzzMemoryCeiling_model_state_machine_Probe_063"
        ));
        return batch;
    }

    private static List<PropertyBasedFuzzScenarioSpec> loadPhaseFourEntries() {
        List<PropertyBasedFuzzScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_064",
            "invariant_precheck_scaleout",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "AutonomousML_PropertyBasedFuzz",
            93,
            5,
            1.15,
            96.0,
            "PropertyBasedFuzzScaleOut_invariant_precheck_Probe_064"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_065",
            "coverage_guided_latencybudget",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "StreamIngest_PropertyBasedFuzz",
            125,
            1,
            1.3,
            91.7,
            "PropertyBasedFuzzLatencyBudget_coverage_guided_Probe_065"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_066",
            "shrink_minimal_case_memoryceiling",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "FinTechLedger_PropertyBasedFuzz",
            163,
            2,
            1.45,
            87.0,
            "PropertyBasedFuzzMemoryCeiling_shrink_minimal_case_Probe_066"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_067",
            "idempotent_roundtrip_regressioncheck",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "EdgeSecurity_PropertyBasedFuzz",
            205,
            3,
            1.6,
            81.1,
            "PropertyBasedFuzzRegressionCheck_idempotent_roundtrip_Probe_067"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_068",
            "model_state_machine_zerodowntime",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "CorePlatform_PropertyBasedFuzz",
            190,
            4,
            1.75,
            72.4,
            "PropertyBasedFuzzZeroDowntime_model_state_machine_Probe_068"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_069",
            "invariant_precheck_staffreview",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "AutonomousML_PropertyBasedFuzz",
            20,
            5,
            1.9,
            91.0,
            "PropertyBasedFuzzStaffReview_invariant_precheck_Probe_069"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_070",
            "coverage_guided_edgeboundary",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "StreamIngest_PropertyBasedFuzz",
            38,
            1,
            2.05,
            96.0,
            "PropertyBasedFuzzEdgeBoundary_coverage_guided_Probe_070"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_071",
            "shrink_minimal_case_faultrecovery",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "FinTechLedger_PropertyBasedFuzz",
            70,
            2,
            2.2,
            93.1,
            "PropertyBasedFuzzFaultRecovery_shrink_minimal_case_Probe_071"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_072",
            "idempotent_roundtrip_shardrebalance",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "EdgeSecurity_PropertyBasedFuzz",
            108,
            3,
            1.0,
            88.4,
            "PropertyBasedFuzzShardRebalance_idempotent_roundtrip_Probe_072"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_073",
            "model_state_machine_lockcontention",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "CorePlatform_PropertyBasedFuzz",
            150,
            4,
            1.15,
            82.5,
            "PropertyBasedFuzzLockContention_model_state_machine_Probe_073"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_074",
            "invariant_precheck_invariantaudit",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "AutonomousML_PropertyBasedFuzz",
            220,
            5,
            1.3,
            73.8,
            "PropertyBasedFuzzInvariantAudit_invariant_precheck_Probe_074"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_075",
            "coverage_guided_failoverdrill",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "StreamIngest_PropertyBasedFuzz",
            50,
            1,
            1.45,
            92.4,
            "PropertyBasedFuzzFailoverDrill_coverage_guided_Probe_075"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_076",
            "shrink_minimal_case_productiontrace",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "FinTechLedger_PropertyBasedFuzz",
            68,
            2,
            1.6,
            89.4,
            "PropertyBasedFuzzProductionTrace_shrink_minimal_case_Probe_076"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_077",
            "idempotent_roundtrip_baseline",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "EdgeSecurity_PropertyBasedFuzz",
            100,
            3,
            1.75,
            94.5,
            "PropertyBasedFuzzBaseline_idempotent_roundtrip_Probe_077"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_078",
            "model_state_machine_streamingload",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "CorePlatform_PropertyBasedFuzz",
            138,
            4,
            1.9,
            89.8,
            "PropertyBasedFuzzStreamingLoad_model_state_machine_Probe_078"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_079",
            "invariant_precheck_scaleout",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "AutonomousML_PropertyBasedFuzz",
            180,
            5,
            2.05,
            83.9,
            "PropertyBasedFuzzScaleOut_invariant_precheck_Probe_079"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_080",
            "coverage_guided_latencybudget",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "StreamIngest_PropertyBasedFuzz",
            250,
            1,
            2.2,
            75.2,
            "PropertyBasedFuzzLatencyBudget_coverage_guided_Probe_080"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_081",
            "shrink_minimal_case_memoryceiling",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "FinTechLedger_PropertyBasedFuzz",
            80,
            2,
            1.0,
            93.8,
            "PropertyBasedFuzzMemoryCeiling_shrink_minimal_case_Probe_081"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_082",
            "idempotent_roundtrip_regressioncheck",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "EdgeSecurity_PropertyBasedFuzz",
            98,
            3,
            1.15,
            90.8,
            "PropertyBasedFuzzRegressionCheck_idempotent_roundtrip_Probe_082"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_083",
            "model_state_machine_zerodowntime",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "CorePlatform_PropertyBasedFuzz",
            130,
            4,
            1.3,
            86.1,
            "PropertyBasedFuzzZeroDowntime_model_state_machine_Probe_083"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_084",
            "invariant_precheck_staffreview",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "AutonomousML_PropertyBasedFuzz",
            168,
            5,
            1.45,
            91.2,
            "PropertyBasedFuzzStaffReview_invariant_precheck_Probe_084"
        ));
        return batch;
    }

    private static List<PropertyBasedFuzzScenarioSpec> loadPhaseFiveEntries() {
        List<PropertyBasedFuzzScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_085",
            "coverage_guided_regressioncheck",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            190,
            1,
            1.6,
            78.0,
            "PropertyBasedFuzzRegressionCheck_coverage_guided_Probe_085"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_086",
            "shrink_minimal_case_zerodowntime",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            20,
            2,
            1.75,
            96.0,
            "PropertyBasedFuzzZeroDowntime_shrink_minimal_case_Probe_086"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_087",
            "idempotent_roundtrip_staffreview",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            38,
            3,
            1.9,
            93.6,
            "PropertyBasedFuzzStaffReview_idempotent_roundtrip_Probe_087"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_088",
            "model_state_machine_edgeboundary",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            70,
            4,
            2.05,
            88.9,
            "PropertyBasedFuzzEdgeBoundary_model_state_machine_Probe_088"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_089",
            "invariant_precheck_faultrecovery",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            108,
            5,
            2.2,
            84.2,
            "PropertyBasedFuzzFaultRecovery_invariant_precheck_Probe_089"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_090",
            "coverage_guided_shardrebalance",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            150,
            1,
            1.0,
            78.3,
            "PropertyBasedFuzzShardRebalance_coverage_guided_Probe_090"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_091",
            "shrink_minimal_case_lockcontention",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            220,
            2,
            1.15,
            79.4,
            "PropertyBasedFuzzLockContention_shrink_minimal_case_Probe_091"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_092",
            "idempotent_roundtrip_invariantaudit",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            50,
            3,
            1.3,
            96.0,
            "PropertyBasedFuzzInvariantAudit_idempotent_roundtrip_Probe_092"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_093",
            "model_state_machine_failoverdrill",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            68,
            4,
            1.45,
            95.0,
            "PropertyBasedFuzzFailoverDrill_model_state_machine_Probe_093"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_094",
            "invariant_precheck_productiontrace",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            100,
            5,
            1.6,
            90.3,
            "PropertyBasedFuzzProductionTrace_invariant_precheck_Probe_094"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_095",
            "coverage_guided_baseline",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            138,
            1,
            1.75,
            85.6,
            "PropertyBasedFuzzBaseline_coverage_guided_Probe_095"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_096",
            "shrink_minimal_case_streamingload",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            180,
            2,
            1.9,
            79.7,
            "PropertyBasedFuzzStreamingLoad_shrink_minimal_case_Probe_096"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_097",
            "idempotent_roundtrip_scaleout",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            250,
            3,
            2.05,
            71.0,
            "PropertyBasedFuzzScaleOut_idempotent_roundtrip_Probe_097"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_098",
            "model_state_machine_latencybudget",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            80,
            4,
            2.2,
            96.0,
            "PropertyBasedFuzzLatencyBudget_model_state_machine_Probe_098"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_099",
            "invariant_precheck_memoryceiling",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            98,
            5,
            1.0,
            96.0,
            "PropertyBasedFuzzMemoryCeiling_invariant_precheck_Probe_099"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_100",
            "coverage_guided_regressioncheck",
            "O_N_LINEAR_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            130,
            1,
            1.15,
            91.7,
            "PropertyBasedFuzzRegressionCheck_coverage_guided_Probe_100"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_shrink_minimal_case_101",
            "shrink_minimal_case_zerodowntime",
            "O_N_LOG_N_PROPERTYBASEDFUZZ",
            "DevProductivity_PropertyBasedFuzz",
            168,
            2,
            1.3,
            87.0,
            "PropertyBasedFuzzZeroDowntime_shrink_minimal_case_Probe_101"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_idempotent_roundtrip_102",
            "idempotent_roundtrip_staffreview",
            "O_N_SQRT_N_PROPERTYBASEDFUZZ",
            "RealTimeAds_PropertyBasedFuzz",
            125,
            3,
            1.45,
            81.1,
            "PropertyBasedFuzzStaffReview_idempotent_roundtrip_Probe_102"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_model_state_machine_103",
            "model_state_machine_edgeboundary",
            "O_N_2_QUAD_PROPERTYBASEDFUZZ",
            "DistributedKV_PropertyBasedFuzz",
            195,
            4,
            1.6,
            72.4,
            "PropertyBasedFuzzEdgeBoundary_model_state_machine_Probe_103"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_invariant_precheck_104",
            "invariant_precheck_faultrecovery",
            "O_1_CONST_PROPERTYBASEDFUZZ",
            "CloudInfra_PropertyBasedFuzz",
            25,
            5,
            1.75,
            91.0,
            "PropertyBasedFuzzFaultRecovery_invariant_precheck_Probe_104"
        ));
        batch.add(new PropertyBasedFuzzScenarioSpec(
            "property_based_fuzz_coverage_guided_105",
            "coverage_guided_shardrebalance",
            "O_LOG_N_PROPERTYBASEDFUZZ",
            "HyperScaleDB_PropertyBasedFuzz",
            43,
            1,
            1.9,
            96.0,
            "PropertyBasedFuzzShardRebalance_coverage_guided_Probe_105"
        ));
        return batch;
    }

    public double computePropertyBasedFuzzShrinkMinimalCaseMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PropertyBasedFuzz.shrink_minimal_case");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computePropertyBasedFuzzIdempotentRoundtripMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PropertyBasedFuzz.idempotent_roundtrip");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computePropertyBasedFuzzModelStateMachineMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PropertyBasedFuzz.model_state_machine");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computePropertyBasedFuzzInvariantPrecheckMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PropertyBasedFuzz.invariant_precheck");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computePropertyBasedFuzzCoverageGuidedMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PropertyBasedFuzz.coverage_guided");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
