package com.skillforge.curriculum.adaptiveengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BktKnowledgeTracerCurriculumModule {

    public record BktKnowledgeTracerScenarioSpec(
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

    public record BktKnowledgeTracerEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<BktKnowledgeTracerScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, BktKnowledgeTracerScenarioSpec> registryIndex = new LinkedHashMap<>();

    public BktKnowledgeTracerCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<BktKnowledgeTracerScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public BktKnowledgeTracerEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<BktKnowledgeTracerScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new BktKnowledgeTracerEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<BktKnowledgeTracerScenarioSpec> loadPhaseOneEntries() {
        List<BktKnowledgeTracerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_001",
            "prior_mastery_p0_edgeboundary",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            33,
            2,
            1.15,
            96.0,
            "BktKnowledgeTracerEdgeBoundary_prior_mastery_p0_Probe_001"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_002",
            "slip_probability_faultrecovery",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            65,
            3,
            1.3,
            91.7,
            "BktKnowledgeTracerFaultRecovery_slip_probability_Probe_002"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_003",
            "guess_probability_shardrebalance",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            103,
            4,
            1.45,
            87.0,
            "BktKnowledgeTracerShardRebalance_guess_probability_Probe_003"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_004",
            "transition_learn_lockcontention",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            145,
            5,
            1.6,
            81.1,
            "BktKnowledgeTracerLockContention_transition_learn_Probe_004"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_005",
            "concept_unlock_invariantaudit",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            215,
            1,
            1.75,
            72.4,
            "BktKnowledgeTracerInvariantAudit_concept_unlock_Probe_005"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_006",
            "prior_mastery_p0_failoverdrill",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            45,
            2,
            1.9,
            91.0,
            "BktKnowledgeTracerFailoverDrill_prior_mastery_p0_Probe_006"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_007",
            "slip_probability_productiontrace",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            63,
            3,
            2.05,
            96.0,
            "BktKnowledgeTracerProductionTrace_slip_probability_Probe_007"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_008",
            "guess_probability_baseline",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            95,
            4,
            2.2,
            93.1,
            "BktKnowledgeTracerBaseline_guess_probability_Probe_008"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_009",
            "transition_learn_streamingload",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            133,
            5,
            1.0,
            88.4,
            "BktKnowledgeTracerStreamingLoad_transition_learn_Probe_009"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_010",
            "concept_unlock_scaleout",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            175,
            1,
            1.15,
            82.5,
            "BktKnowledgeTracerScaleOut_concept_unlock_Probe_010"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_011",
            "prior_mastery_p0_latencybudget",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            245,
            2,
            1.3,
            73.8,
            "BktKnowledgeTracerLatencyBudget_prior_mastery_p0_Probe_011"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_012",
            "slip_probability_memoryceiling",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            75,
            3,
            1.45,
            92.4,
            "BktKnowledgeTracerMemoryCeiling_slip_probability_Probe_012"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_013",
            "guess_probability_regressioncheck",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            93,
            4,
            1.6,
            89.4,
            "BktKnowledgeTracerRegressionCheck_guess_probability_Probe_013"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_014",
            "transition_learn_zerodowntime",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            125,
            5,
            1.75,
            94.5,
            "BktKnowledgeTracerZeroDowntime_transition_learn_Probe_014"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_015",
            "concept_unlock_staffreview",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            163,
            1,
            1.9,
            89.8,
            "BktKnowledgeTracerStaffReview_concept_unlock_Probe_015"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_016",
            "prior_mastery_p0_edgeboundary",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            205,
            2,
            2.05,
            83.9,
            "BktKnowledgeTracerEdgeBoundary_prior_mastery_p0_Probe_016"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_017",
            "slip_probability_faultrecovery",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            190,
            3,
            2.2,
            75.2,
            "BktKnowledgeTracerFaultRecovery_slip_probability_Probe_017"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_018",
            "guess_probability_shardrebalance",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            20,
            4,
            1.0,
            93.8,
            "BktKnowledgeTracerShardRebalance_guess_probability_Probe_018"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_019",
            "transition_learn_lockcontention",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            38,
            5,
            1.15,
            90.8,
            "BktKnowledgeTracerLockContention_transition_learn_Probe_019"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_020",
            "concept_unlock_invariantaudit",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            70,
            1,
            1.3,
            86.1,
            "BktKnowledgeTracerInvariantAudit_concept_unlock_Probe_020"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_021",
            "prior_mastery_p0_failoverdrill",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            108,
            2,
            1.45,
            91.2,
            "BktKnowledgeTracerFailoverDrill_prior_mastery_p0_Probe_021"
        ));
        return batch;
    }

    private static List<BktKnowledgeTracerScenarioSpec> loadPhaseTwoEntries() {
        List<BktKnowledgeTracerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_022",
            "slip_probability_lockcontention",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "FinTechLedger_BktKnowledgeTracer",
            215,
            3,
            1.6,
            78.0,
            "BktKnowledgeTracerLockContention_slip_probability_Probe_022"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_023",
            "guess_probability_invariantaudit",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "EdgeSecurity_BktKnowledgeTracer",
            45,
            4,
            1.75,
            96.0,
            "BktKnowledgeTracerInvariantAudit_guess_probability_Probe_023"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_024",
            "transition_learn_failoverdrill",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "CorePlatform_BktKnowledgeTracer",
            63,
            5,
            1.9,
            93.6,
            "BktKnowledgeTracerFailoverDrill_transition_learn_Probe_024"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_025",
            "concept_unlock_productiontrace",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "AutonomousML_BktKnowledgeTracer",
            95,
            1,
            2.05,
            88.9,
            "BktKnowledgeTracerProductionTrace_concept_unlock_Probe_025"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_026",
            "prior_mastery_p0_baseline",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "StreamIngest_BktKnowledgeTracer",
            133,
            2,
            2.2,
            84.2,
            "BktKnowledgeTracerBaseline_prior_mastery_p0_Probe_026"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_027",
            "slip_probability_streamingload",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "FinTechLedger_BktKnowledgeTracer",
            175,
            3,
            1.0,
            78.3,
            "BktKnowledgeTracerStreamingLoad_slip_probability_Probe_027"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_028",
            "guess_probability_scaleout",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "EdgeSecurity_BktKnowledgeTracer",
            245,
            4,
            1.15,
            79.4,
            "BktKnowledgeTracerScaleOut_guess_probability_Probe_028"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_029",
            "transition_learn_latencybudget",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "CorePlatform_BktKnowledgeTracer",
            75,
            5,
            1.3,
            96.0,
            "BktKnowledgeTracerLatencyBudget_transition_learn_Probe_029"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_030",
            "concept_unlock_memoryceiling",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "AutonomousML_BktKnowledgeTracer",
            93,
            1,
            1.45,
            95.0,
            "BktKnowledgeTracerMemoryCeiling_concept_unlock_Probe_030"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_031",
            "prior_mastery_p0_regressioncheck",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "StreamIngest_BktKnowledgeTracer",
            125,
            2,
            1.6,
            90.3,
            "BktKnowledgeTracerRegressionCheck_prior_mastery_p0_Probe_031"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_032",
            "slip_probability_zerodowntime",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "FinTechLedger_BktKnowledgeTracer",
            163,
            3,
            1.75,
            85.6,
            "BktKnowledgeTracerZeroDowntime_slip_probability_Probe_032"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_033",
            "guess_probability_staffreview",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "EdgeSecurity_BktKnowledgeTracer",
            205,
            4,
            1.9,
            79.7,
            "BktKnowledgeTracerStaffReview_guess_probability_Probe_033"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_034",
            "transition_learn_edgeboundary",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "CorePlatform_BktKnowledgeTracer",
            190,
            5,
            2.05,
            71.0,
            "BktKnowledgeTracerEdgeBoundary_transition_learn_Probe_034"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_035",
            "concept_unlock_faultrecovery",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "AutonomousML_BktKnowledgeTracer",
            20,
            1,
            2.2,
            96.0,
            "BktKnowledgeTracerFaultRecovery_concept_unlock_Probe_035"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_036",
            "prior_mastery_p0_shardrebalance",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "StreamIngest_BktKnowledgeTracer",
            38,
            2,
            1.0,
            96.0,
            "BktKnowledgeTracerShardRebalance_prior_mastery_p0_Probe_036"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_037",
            "slip_probability_lockcontention",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "FinTechLedger_BktKnowledgeTracer",
            70,
            3,
            1.15,
            91.7,
            "BktKnowledgeTracerLockContention_slip_probability_Probe_037"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_038",
            "guess_probability_invariantaudit",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "EdgeSecurity_BktKnowledgeTracer",
            108,
            4,
            1.3,
            87.0,
            "BktKnowledgeTracerInvariantAudit_guess_probability_Probe_038"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_039",
            "transition_learn_failoverdrill",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "CorePlatform_BktKnowledgeTracer",
            150,
            5,
            1.45,
            81.1,
            "BktKnowledgeTracerFailoverDrill_transition_learn_Probe_039"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_040",
            "concept_unlock_productiontrace",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "AutonomousML_BktKnowledgeTracer",
            220,
            1,
            1.6,
            72.4,
            "BktKnowledgeTracerProductionTrace_concept_unlock_Probe_040"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_041",
            "prior_mastery_p0_baseline",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "StreamIngest_BktKnowledgeTracer",
            50,
            2,
            1.75,
            91.0,
            "BktKnowledgeTracerBaseline_prior_mastery_p0_Probe_041"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_042",
            "slip_probability_streamingload",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "FinTechLedger_BktKnowledgeTracer",
            68,
            3,
            1.9,
            96.0,
            "BktKnowledgeTracerStreamingLoad_slip_probability_Probe_042"
        ));
        return batch;
    }

    private static List<BktKnowledgeTracerScenarioSpec> loadPhaseThreeEntries() {
        List<BktKnowledgeTracerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_043",
            "guess_probability_productiontrace",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            133,
            4,
            2.05,
            89.8,
            "BktKnowledgeTracerProductionTrace_guess_probability_Probe_043"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_044",
            "transition_learn_baseline",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            175,
            5,
            2.2,
            83.9,
            "BktKnowledgeTracerBaseline_transition_learn_Probe_044"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_045",
            "concept_unlock_streamingload",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            245,
            1,
            1.0,
            75.2,
            "BktKnowledgeTracerStreamingLoad_concept_unlock_Probe_045"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_046",
            "prior_mastery_p0_scaleout",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            75,
            2,
            1.15,
            93.8,
            "BktKnowledgeTracerScaleOut_prior_mastery_p0_Probe_046"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_047",
            "slip_probability_latencybudget",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            93,
            3,
            1.3,
            90.8,
            "BktKnowledgeTracerLatencyBudget_slip_probability_Probe_047"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_048",
            "guess_probability_memoryceiling",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            125,
            4,
            1.45,
            86.1,
            "BktKnowledgeTracerMemoryCeiling_guess_probability_Probe_048"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_049",
            "transition_learn_regressioncheck",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            163,
            5,
            1.6,
            91.2,
            "BktKnowledgeTracerRegressionCheck_transition_learn_Probe_049"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_050",
            "concept_unlock_zerodowntime",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            205,
            1,
            1.75,
            85.3,
            "BktKnowledgeTracerZeroDowntime_concept_unlock_Probe_050"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_051",
            "prior_mastery_p0_staffreview",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            190,
            2,
            1.9,
            76.6,
            "BktKnowledgeTracerStaffReview_prior_mastery_p0_Probe_051"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_052",
            "slip_probability_edgeboundary",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            20,
            3,
            2.05,
            95.2,
            "BktKnowledgeTracerEdgeBoundary_slip_probability_Probe_052"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_053",
            "guess_probability_faultrecovery",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            38,
            4,
            2.2,
            92.2,
            "BktKnowledgeTracerFaultRecovery_guess_probability_Probe_053"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_054",
            "transition_learn_shardrebalance",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            70,
            5,
            1.0,
            87.5,
            "BktKnowledgeTracerShardRebalance_transition_learn_Probe_054"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_055",
            "concept_unlock_lockcontention",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            108,
            1,
            1.15,
            82.8,
            "BktKnowledgeTracerLockContention_concept_unlock_Probe_055"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_056",
            "prior_mastery_p0_invariantaudit",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            150,
            2,
            1.3,
            86.7,
            "BktKnowledgeTracerInvariantAudit_prior_mastery_p0_Probe_056"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_057",
            "slip_probability_failoverdrill",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            220,
            3,
            1.45,
            78.0,
            "BktKnowledgeTracerFailoverDrill_slip_probability_Probe_057"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_058",
            "guess_probability_productiontrace",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            50,
            4,
            1.6,
            96.0,
            "BktKnowledgeTracerProductionTrace_guess_probability_Probe_058"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_059",
            "transition_learn_baseline",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            68,
            5,
            1.75,
            93.6,
            "BktKnowledgeTracerBaseline_transition_learn_Probe_059"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_060",
            "concept_unlock_streamingload",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            100,
            1,
            1.9,
            88.9,
            "BktKnowledgeTracerStreamingLoad_concept_unlock_Probe_060"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_061",
            "prior_mastery_p0_scaleout",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            138,
            2,
            2.05,
            84.2,
            "BktKnowledgeTracerScaleOut_prior_mastery_p0_Probe_061"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_062",
            "slip_probability_latencybudget",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            180,
            3,
            2.2,
            78.3,
            "BktKnowledgeTracerLatencyBudget_slip_probability_Probe_062"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_063",
            "guess_probability_memoryceiling",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            250,
            4,
            1.0,
            79.4,
            "BktKnowledgeTracerMemoryCeiling_guess_probability_Probe_063"
        ));
        return batch;
    }

    private static List<BktKnowledgeTracerScenarioSpec> loadPhaseFourEntries() {
        List<BktKnowledgeTracerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_064",
            "transition_learn_scaleout",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "AutonomousML_BktKnowledgeTracer",
            93,
            5,
            1.15,
            96.0,
            "BktKnowledgeTracerScaleOut_transition_learn_Probe_064"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_065",
            "concept_unlock_latencybudget",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "StreamIngest_BktKnowledgeTracer",
            125,
            1,
            1.3,
            91.7,
            "BktKnowledgeTracerLatencyBudget_concept_unlock_Probe_065"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_066",
            "prior_mastery_p0_memoryceiling",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "FinTechLedger_BktKnowledgeTracer",
            163,
            2,
            1.45,
            87.0,
            "BktKnowledgeTracerMemoryCeiling_prior_mastery_p0_Probe_066"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_067",
            "slip_probability_regressioncheck",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "EdgeSecurity_BktKnowledgeTracer",
            205,
            3,
            1.6,
            81.1,
            "BktKnowledgeTracerRegressionCheck_slip_probability_Probe_067"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_068",
            "guess_probability_zerodowntime",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "CorePlatform_BktKnowledgeTracer",
            190,
            4,
            1.75,
            72.4,
            "BktKnowledgeTracerZeroDowntime_guess_probability_Probe_068"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_069",
            "transition_learn_staffreview",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "AutonomousML_BktKnowledgeTracer",
            20,
            5,
            1.9,
            91.0,
            "BktKnowledgeTracerStaffReview_transition_learn_Probe_069"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_070",
            "concept_unlock_edgeboundary",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "StreamIngest_BktKnowledgeTracer",
            38,
            1,
            2.05,
            96.0,
            "BktKnowledgeTracerEdgeBoundary_concept_unlock_Probe_070"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_071",
            "prior_mastery_p0_faultrecovery",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "FinTechLedger_BktKnowledgeTracer",
            70,
            2,
            2.2,
            93.1,
            "BktKnowledgeTracerFaultRecovery_prior_mastery_p0_Probe_071"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_072",
            "slip_probability_shardrebalance",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "EdgeSecurity_BktKnowledgeTracer",
            108,
            3,
            1.0,
            88.4,
            "BktKnowledgeTracerShardRebalance_slip_probability_Probe_072"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_073",
            "guess_probability_lockcontention",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "CorePlatform_BktKnowledgeTracer",
            150,
            4,
            1.15,
            82.5,
            "BktKnowledgeTracerLockContention_guess_probability_Probe_073"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_074",
            "transition_learn_invariantaudit",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "AutonomousML_BktKnowledgeTracer",
            220,
            5,
            1.3,
            73.8,
            "BktKnowledgeTracerInvariantAudit_transition_learn_Probe_074"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_075",
            "concept_unlock_failoverdrill",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "StreamIngest_BktKnowledgeTracer",
            50,
            1,
            1.45,
            92.4,
            "BktKnowledgeTracerFailoverDrill_concept_unlock_Probe_075"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_076",
            "prior_mastery_p0_productiontrace",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "FinTechLedger_BktKnowledgeTracer",
            68,
            2,
            1.6,
            89.4,
            "BktKnowledgeTracerProductionTrace_prior_mastery_p0_Probe_076"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_077",
            "slip_probability_baseline",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "EdgeSecurity_BktKnowledgeTracer",
            100,
            3,
            1.75,
            94.5,
            "BktKnowledgeTracerBaseline_slip_probability_Probe_077"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_078",
            "guess_probability_streamingload",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "CorePlatform_BktKnowledgeTracer",
            138,
            4,
            1.9,
            89.8,
            "BktKnowledgeTracerStreamingLoad_guess_probability_Probe_078"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_079",
            "transition_learn_scaleout",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "AutonomousML_BktKnowledgeTracer",
            180,
            5,
            2.05,
            83.9,
            "BktKnowledgeTracerScaleOut_transition_learn_Probe_079"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_080",
            "concept_unlock_latencybudget",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "StreamIngest_BktKnowledgeTracer",
            250,
            1,
            2.2,
            75.2,
            "BktKnowledgeTracerLatencyBudget_concept_unlock_Probe_080"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_081",
            "prior_mastery_p0_memoryceiling",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "FinTechLedger_BktKnowledgeTracer",
            80,
            2,
            1.0,
            93.8,
            "BktKnowledgeTracerMemoryCeiling_prior_mastery_p0_Probe_081"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_082",
            "slip_probability_regressioncheck",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "EdgeSecurity_BktKnowledgeTracer",
            98,
            3,
            1.15,
            90.8,
            "BktKnowledgeTracerRegressionCheck_slip_probability_Probe_082"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_083",
            "guess_probability_zerodowntime",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "CorePlatform_BktKnowledgeTracer",
            130,
            4,
            1.3,
            86.1,
            "BktKnowledgeTracerZeroDowntime_guess_probability_Probe_083"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_084",
            "transition_learn_staffreview",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "AutonomousML_BktKnowledgeTracer",
            168,
            5,
            1.45,
            91.2,
            "BktKnowledgeTracerStaffReview_transition_learn_Probe_084"
        ));
        return batch;
    }

    private static List<BktKnowledgeTracerScenarioSpec> loadPhaseFiveEntries() {
        List<BktKnowledgeTracerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_085",
            "concept_unlock_regressioncheck",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            190,
            1,
            1.6,
            78.0,
            "BktKnowledgeTracerRegressionCheck_concept_unlock_Probe_085"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_086",
            "prior_mastery_p0_zerodowntime",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            20,
            2,
            1.75,
            96.0,
            "BktKnowledgeTracerZeroDowntime_prior_mastery_p0_Probe_086"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_087",
            "slip_probability_staffreview",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            38,
            3,
            1.9,
            93.6,
            "BktKnowledgeTracerStaffReview_slip_probability_Probe_087"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_088",
            "guess_probability_edgeboundary",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            70,
            4,
            2.05,
            88.9,
            "BktKnowledgeTracerEdgeBoundary_guess_probability_Probe_088"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_089",
            "transition_learn_faultrecovery",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            108,
            5,
            2.2,
            84.2,
            "BktKnowledgeTracerFaultRecovery_transition_learn_Probe_089"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_090",
            "concept_unlock_shardrebalance",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            150,
            1,
            1.0,
            78.3,
            "BktKnowledgeTracerShardRebalance_concept_unlock_Probe_090"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_091",
            "prior_mastery_p0_lockcontention",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            220,
            2,
            1.15,
            79.4,
            "BktKnowledgeTracerLockContention_prior_mastery_p0_Probe_091"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_092",
            "slip_probability_invariantaudit",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            50,
            3,
            1.3,
            96.0,
            "BktKnowledgeTracerInvariantAudit_slip_probability_Probe_092"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_093",
            "guess_probability_failoverdrill",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            68,
            4,
            1.45,
            95.0,
            "BktKnowledgeTracerFailoverDrill_guess_probability_Probe_093"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_094",
            "transition_learn_productiontrace",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            100,
            5,
            1.6,
            90.3,
            "BktKnowledgeTracerProductionTrace_transition_learn_Probe_094"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_095",
            "concept_unlock_baseline",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            138,
            1,
            1.75,
            85.6,
            "BktKnowledgeTracerBaseline_concept_unlock_Probe_095"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_096",
            "prior_mastery_p0_streamingload",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            180,
            2,
            1.9,
            79.7,
            "BktKnowledgeTracerStreamingLoad_prior_mastery_p0_Probe_096"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_097",
            "slip_probability_scaleout",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            250,
            3,
            2.05,
            71.0,
            "BktKnowledgeTracerScaleOut_slip_probability_Probe_097"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_098",
            "guess_probability_latencybudget",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            80,
            4,
            2.2,
            96.0,
            "BktKnowledgeTracerLatencyBudget_guess_probability_Probe_098"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_099",
            "transition_learn_memoryceiling",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            98,
            5,
            1.0,
            96.0,
            "BktKnowledgeTracerMemoryCeiling_transition_learn_Probe_099"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_100",
            "concept_unlock_regressioncheck",
            "O_N_LINEAR_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            130,
            1,
            1.15,
            91.7,
            "BktKnowledgeTracerRegressionCheck_concept_unlock_Probe_100"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_prior_mastery_p0_101",
            "prior_mastery_p0_zerodowntime",
            "O_N_LOG_N_BKTKNOWLEDGETRACER",
            "DevProductivity_BktKnowledgeTracer",
            168,
            2,
            1.3,
            87.0,
            "BktKnowledgeTracerZeroDowntime_prior_mastery_p0_Probe_101"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_slip_probability_102",
            "slip_probability_staffreview",
            "O_N_SQRT_N_BKTKNOWLEDGETRACER",
            "RealTimeAds_BktKnowledgeTracer",
            125,
            3,
            1.45,
            81.1,
            "BktKnowledgeTracerStaffReview_slip_probability_Probe_102"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_guess_probability_103",
            "guess_probability_edgeboundary",
            "O_N_2_QUAD_BKTKNOWLEDGETRACER",
            "DistributedKV_BktKnowledgeTracer",
            195,
            4,
            1.6,
            72.4,
            "BktKnowledgeTracerEdgeBoundary_guess_probability_Probe_103"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_transition_learn_104",
            "transition_learn_faultrecovery",
            "O_1_CONST_BKTKNOWLEDGETRACER",
            "CloudInfra_BktKnowledgeTracer",
            25,
            5,
            1.75,
            91.0,
            "BktKnowledgeTracerFaultRecovery_transition_learn_Probe_104"
        ));
        batch.add(new BktKnowledgeTracerScenarioSpec(
            "bkt_knowledge_tracer_concept_unlock_105",
            "concept_unlock_shardrebalance",
            "O_LOG_N_BKTKNOWLEDGETRACER",
            "HyperScaleDB_BktKnowledgeTracer",
            43,
            1,
            1.9,
            96.0,
            "BktKnowledgeTracerShardRebalance_concept_unlock_Probe_105"
        ));
        return batch;
    }

    public double computeBktKnowledgeTracerPriorMasteryP0MasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BktKnowledgeTracer.prior_mastery_p0");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBktKnowledgeTracerSlipProbabilityMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BktKnowledgeTracer.slip_probability");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBktKnowledgeTracerGuessProbabilityMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BktKnowledgeTracer.guess_probability");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBktKnowledgeTracerTransitionLearnMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BktKnowledgeTracer.transition_learn");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBktKnowledgeTracerConceptUnlockMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BktKnowledgeTracer.concept_unlock");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
