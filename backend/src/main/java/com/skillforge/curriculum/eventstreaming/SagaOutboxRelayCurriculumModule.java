package com.skillforge.curriculum.eventstreaming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SagaOutboxRelayCurriculumModule {

    public record SagaOutboxRelayScenarioSpec(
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

    public record SagaOutboxRelayEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<SagaOutboxRelayScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, SagaOutboxRelayScenarioSpec> registryIndex = new LinkedHashMap<>();

    public SagaOutboxRelayCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<SagaOutboxRelayScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public SagaOutboxRelayEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<SagaOutboxRelayScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new SagaOutboxRelayEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<SagaOutboxRelayScenarioSpec> loadPhaseOneEntries() {
        List<SagaOutboxRelayScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_001",
            "transactional_outbox_edgeboundary",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            33,
            2,
            1.15,
            96.0,
            "SagaOutboxRelayEdgeBoundary_transactional_outbox_Probe_001"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_002",
            "compensating_action_faultrecovery",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            65,
            3,
            1.3,
            91.7,
            "SagaOutboxRelayFaultRecovery_compensating_action_Probe_002"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_003",
            "idempotency_key_shardrebalance",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            103,
            4,
            1.45,
            87.0,
            "SagaOutboxRelayShardRebalance_idempotency_key_Probe_003"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_004",
            "cdc_debezium_tail_lockcontention",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            145,
            5,
            1.6,
            81.1,
            "SagaOutboxRelayLockContention_cdc_debezium_tail_Probe_004"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_005",
            "choreography_hop_invariantaudit",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            215,
            1,
            1.75,
            72.4,
            "SagaOutboxRelayInvariantAudit_choreography_hop_Probe_005"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_006",
            "transactional_outbox_failoverdrill",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            45,
            2,
            1.9,
            91.0,
            "SagaOutboxRelayFailoverDrill_transactional_outbox_Probe_006"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_007",
            "compensating_action_productiontrace",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            63,
            3,
            2.05,
            96.0,
            "SagaOutboxRelayProductionTrace_compensating_action_Probe_007"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_008",
            "idempotency_key_baseline",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            95,
            4,
            2.2,
            93.1,
            "SagaOutboxRelayBaseline_idempotency_key_Probe_008"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_009",
            "cdc_debezium_tail_streamingload",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            133,
            5,
            1.0,
            88.4,
            "SagaOutboxRelayStreamingLoad_cdc_debezium_tail_Probe_009"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_010",
            "choreography_hop_scaleout",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            175,
            1,
            1.15,
            82.5,
            "SagaOutboxRelayScaleOut_choreography_hop_Probe_010"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_011",
            "transactional_outbox_latencybudget",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            245,
            2,
            1.3,
            73.8,
            "SagaOutboxRelayLatencyBudget_transactional_outbox_Probe_011"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_012",
            "compensating_action_memoryceiling",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            75,
            3,
            1.45,
            92.4,
            "SagaOutboxRelayMemoryCeiling_compensating_action_Probe_012"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_013",
            "idempotency_key_regressioncheck",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            93,
            4,
            1.6,
            89.4,
            "SagaOutboxRelayRegressionCheck_idempotency_key_Probe_013"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_014",
            "cdc_debezium_tail_zerodowntime",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            125,
            5,
            1.75,
            94.5,
            "SagaOutboxRelayZeroDowntime_cdc_debezium_tail_Probe_014"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_015",
            "choreography_hop_staffreview",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            163,
            1,
            1.9,
            89.8,
            "SagaOutboxRelayStaffReview_choreography_hop_Probe_015"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_016",
            "transactional_outbox_edgeboundary",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            205,
            2,
            2.05,
            83.9,
            "SagaOutboxRelayEdgeBoundary_transactional_outbox_Probe_016"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_017",
            "compensating_action_faultrecovery",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            190,
            3,
            2.2,
            75.2,
            "SagaOutboxRelayFaultRecovery_compensating_action_Probe_017"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_018",
            "idempotency_key_shardrebalance",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            20,
            4,
            1.0,
            93.8,
            "SagaOutboxRelayShardRebalance_idempotency_key_Probe_018"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_019",
            "cdc_debezium_tail_lockcontention",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            38,
            5,
            1.15,
            90.8,
            "SagaOutboxRelayLockContention_cdc_debezium_tail_Probe_019"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_020",
            "choreography_hop_invariantaudit",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            70,
            1,
            1.3,
            86.1,
            "SagaOutboxRelayInvariantAudit_choreography_hop_Probe_020"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_021",
            "transactional_outbox_failoverdrill",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            108,
            2,
            1.45,
            91.2,
            "SagaOutboxRelayFailoverDrill_transactional_outbox_Probe_021"
        ));
        return batch;
    }

    private static List<SagaOutboxRelayScenarioSpec> loadPhaseTwoEntries() {
        List<SagaOutboxRelayScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_022",
            "compensating_action_lockcontention",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "FinTechLedger_SagaOutboxRelay",
            215,
            3,
            1.6,
            78.0,
            "SagaOutboxRelayLockContention_compensating_action_Probe_022"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_023",
            "idempotency_key_invariantaudit",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "EdgeSecurity_SagaOutboxRelay",
            45,
            4,
            1.75,
            96.0,
            "SagaOutboxRelayInvariantAudit_idempotency_key_Probe_023"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_024",
            "cdc_debezium_tail_failoverdrill",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "CorePlatform_SagaOutboxRelay",
            63,
            5,
            1.9,
            93.6,
            "SagaOutboxRelayFailoverDrill_cdc_debezium_tail_Probe_024"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_025",
            "choreography_hop_productiontrace",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "AutonomousML_SagaOutboxRelay",
            95,
            1,
            2.05,
            88.9,
            "SagaOutboxRelayProductionTrace_choreography_hop_Probe_025"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_026",
            "transactional_outbox_baseline",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "StreamIngest_SagaOutboxRelay",
            133,
            2,
            2.2,
            84.2,
            "SagaOutboxRelayBaseline_transactional_outbox_Probe_026"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_027",
            "compensating_action_streamingload",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "FinTechLedger_SagaOutboxRelay",
            175,
            3,
            1.0,
            78.3,
            "SagaOutboxRelayStreamingLoad_compensating_action_Probe_027"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_028",
            "idempotency_key_scaleout",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "EdgeSecurity_SagaOutboxRelay",
            245,
            4,
            1.15,
            79.4,
            "SagaOutboxRelayScaleOut_idempotency_key_Probe_028"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_029",
            "cdc_debezium_tail_latencybudget",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "CorePlatform_SagaOutboxRelay",
            75,
            5,
            1.3,
            96.0,
            "SagaOutboxRelayLatencyBudget_cdc_debezium_tail_Probe_029"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_030",
            "choreography_hop_memoryceiling",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "AutonomousML_SagaOutboxRelay",
            93,
            1,
            1.45,
            95.0,
            "SagaOutboxRelayMemoryCeiling_choreography_hop_Probe_030"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_031",
            "transactional_outbox_regressioncheck",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "StreamIngest_SagaOutboxRelay",
            125,
            2,
            1.6,
            90.3,
            "SagaOutboxRelayRegressionCheck_transactional_outbox_Probe_031"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_032",
            "compensating_action_zerodowntime",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "FinTechLedger_SagaOutboxRelay",
            163,
            3,
            1.75,
            85.6,
            "SagaOutboxRelayZeroDowntime_compensating_action_Probe_032"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_033",
            "idempotency_key_staffreview",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "EdgeSecurity_SagaOutboxRelay",
            205,
            4,
            1.9,
            79.7,
            "SagaOutboxRelayStaffReview_idempotency_key_Probe_033"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_034",
            "cdc_debezium_tail_edgeboundary",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "CorePlatform_SagaOutboxRelay",
            190,
            5,
            2.05,
            71.0,
            "SagaOutboxRelayEdgeBoundary_cdc_debezium_tail_Probe_034"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_035",
            "choreography_hop_faultrecovery",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "AutonomousML_SagaOutboxRelay",
            20,
            1,
            2.2,
            96.0,
            "SagaOutboxRelayFaultRecovery_choreography_hop_Probe_035"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_036",
            "transactional_outbox_shardrebalance",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "StreamIngest_SagaOutboxRelay",
            38,
            2,
            1.0,
            96.0,
            "SagaOutboxRelayShardRebalance_transactional_outbox_Probe_036"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_037",
            "compensating_action_lockcontention",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "FinTechLedger_SagaOutboxRelay",
            70,
            3,
            1.15,
            91.7,
            "SagaOutboxRelayLockContention_compensating_action_Probe_037"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_038",
            "idempotency_key_invariantaudit",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "EdgeSecurity_SagaOutboxRelay",
            108,
            4,
            1.3,
            87.0,
            "SagaOutboxRelayInvariantAudit_idempotency_key_Probe_038"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_039",
            "cdc_debezium_tail_failoverdrill",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "CorePlatform_SagaOutboxRelay",
            150,
            5,
            1.45,
            81.1,
            "SagaOutboxRelayFailoverDrill_cdc_debezium_tail_Probe_039"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_040",
            "choreography_hop_productiontrace",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "AutonomousML_SagaOutboxRelay",
            220,
            1,
            1.6,
            72.4,
            "SagaOutboxRelayProductionTrace_choreography_hop_Probe_040"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_041",
            "transactional_outbox_baseline",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "StreamIngest_SagaOutboxRelay",
            50,
            2,
            1.75,
            91.0,
            "SagaOutboxRelayBaseline_transactional_outbox_Probe_041"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_042",
            "compensating_action_streamingload",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "FinTechLedger_SagaOutboxRelay",
            68,
            3,
            1.9,
            96.0,
            "SagaOutboxRelayStreamingLoad_compensating_action_Probe_042"
        ));
        return batch;
    }

    private static List<SagaOutboxRelayScenarioSpec> loadPhaseThreeEntries() {
        List<SagaOutboxRelayScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_043",
            "idempotency_key_productiontrace",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            133,
            4,
            2.05,
            89.8,
            "SagaOutboxRelayProductionTrace_idempotency_key_Probe_043"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_044",
            "cdc_debezium_tail_baseline",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            175,
            5,
            2.2,
            83.9,
            "SagaOutboxRelayBaseline_cdc_debezium_tail_Probe_044"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_045",
            "choreography_hop_streamingload",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            245,
            1,
            1.0,
            75.2,
            "SagaOutboxRelayStreamingLoad_choreography_hop_Probe_045"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_046",
            "transactional_outbox_scaleout",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            75,
            2,
            1.15,
            93.8,
            "SagaOutboxRelayScaleOut_transactional_outbox_Probe_046"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_047",
            "compensating_action_latencybudget",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            93,
            3,
            1.3,
            90.8,
            "SagaOutboxRelayLatencyBudget_compensating_action_Probe_047"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_048",
            "idempotency_key_memoryceiling",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            125,
            4,
            1.45,
            86.1,
            "SagaOutboxRelayMemoryCeiling_idempotency_key_Probe_048"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_049",
            "cdc_debezium_tail_regressioncheck",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            163,
            5,
            1.6,
            91.2,
            "SagaOutboxRelayRegressionCheck_cdc_debezium_tail_Probe_049"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_050",
            "choreography_hop_zerodowntime",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            205,
            1,
            1.75,
            85.3,
            "SagaOutboxRelayZeroDowntime_choreography_hop_Probe_050"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_051",
            "transactional_outbox_staffreview",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            190,
            2,
            1.9,
            76.6,
            "SagaOutboxRelayStaffReview_transactional_outbox_Probe_051"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_052",
            "compensating_action_edgeboundary",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            20,
            3,
            2.05,
            95.2,
            "SagaOutboxRelayEdgeBoundary_compensating_action_Probe_052"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_053",
            "idempotency_key_faultrecovery",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            38,
            4,
            2.2,
            92.2,
            "SagaOutboxRelayFaultRecovery_idempotency_key_Probe_053"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_054",
            "cdc_debezium_tail_shardrebalance",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            70,
            5,
            1.0,
            87.5,
            "SagaOutboxRelayShardRebalance_cdc_debezium_tail_Probe_054"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_055",
            "choreography_hop_lockcontention",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            108,
            1,
            1.15,
            82.8,
            "SagaOutboxRelayLockContention_choreography_hop_Probe_055"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_056",
            "transactional_outbox_invariantaudit",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            150,
            2,
            1.3,
            86.7,
            "SagaOutboxRelayInvariantAudit_transactional_outbox_Probe_056"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_057",
            "compensating_action_failoverdrill",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            220,
            3,
            1.45,
            78.0,
            "SagaOutboxRelayFailoverDrill_compensating_action_Probe_057"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_058",
            "idempotency_key_productiontrace",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            50,
            4,
            1.6,
            96.0,
            "SagaOutboxRelayProductionTrace_idempotency_key_Probe_058"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_059",
            "cdc_debezium_tail_baseline",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            68,
            5,
            1.75,
            93.6,
            "SagaOutboxRelayBaseline_cdc_debezium_tail_Probe_059"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_060",
            "choreography_hop_streamingload",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            100,
            1,
            1.9,
            88.9,
            "SagaOutboxRelayStreamingLoad_choreography_hop_Probe_060"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_061",
            "transactional_outbox_scaleout",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            138,
            2,
            2.05,
            84.2,
            "SagaOutboxRelayScaleOut_transactional_outbox_Probe_061"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_062",
            "compensating_action_latencybudget",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            180,
            3,
            2.2,
            78.3,
            "SagaOutboxRelayLatencyBudget_compensating_action_Probe_062"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_063",
            "idempotency_key_memoryceiling",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            250,
            4,
            1.0,
            79.4,
            "SagaOutboxRelayMemoryCeiling_idempotency_key_Probe_063"
        ));
        return batch;
    }

    private static List<SagaOutboxRelayScenarioSpec> loadPhaseFourEntries() {
        List<SagaOutboxRelayScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_064",
            "cdc_debezium_tail_scaleout",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "AutonomousML_SagaOutboxRelay",
            93,
            5,
            1.15,
            96.0,
            "SagaOutboxRelayScaleOut_cdc_debezium_tail_Probe_064"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_065",
            "choreography_hop_latencybudget",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "StreamIngest_SagaOutboxRelay",
            125,
            1,
            1.3,
            91.7,
            "SagaOutboxRelayLatencyBudget_choreography_hop_Probe_065"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_066",
            "transactional_outbox_memoryceiling",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "FinTechLedger_SagaOutboxRelay",
            163,
            2,
            1.45,
            87.0,
            "SagaOutboxRelayMemoryCeiling_transactional_outbox_Probe_066"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_067",
            "compensating_action_regressioncheck",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "EdgeSecurity_SagaOutboxRelay",
            205,
            3,
            1.6,
            81.1,
            "SagaOutboxRelayRegressionCheck_compensating_action_Probe_067"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_068",
            "idempotency_key_zerodowntime",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "CorePlatform_SagaOutboxRelay",
            190,
            4,
            1.75,
            72.4,
            "SagaOutboxRelayZeroDowntime_idempotency_key_Probe_068"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_069",
            "cdc_debezium_tail_staffreview",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "AutonomousML_SagaOutboxRelay",
            20,
            5,
            1.9,
            91.0,
            "SagaOutboxRelayStaffReview_cdc_debezium_tail_Probe_069"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_070",
            "choreography_hop_edgeboundary",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "StreamIngest_SagaOutboxRelay",
            38,
            1,
            2.05,
            96.0,
            "SagaOutboxRelayEdgeBoundary_choreography_hop_Probe_070"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_071",
            "transactional_outbox_faultrecovery",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "FinTechLedger_SagaOutboxRelay",
            70,
            2,
            2.2,
            93.1,
            "SagaOutboxRelayFaultRecovery_transactional_outbox_Probe_071"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_072",
            "compensating_action_shardrebalance",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "EdgeSecurity_SagaOutboxRelay",
            108,
            3,
            1.0,
            88.4,
            "SagaOutboxRelayShardRebalance_compensating_action_Probe_072"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_073",
            "idempotency_key_lockcontention",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "CorePlatform_SagaOutboxRelay",
            150,
            4,
            1.15,
            82.5,
            "SagaOutboxRelayLockContention_idempotency_key_Probe_073"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_074",
            "cdc_debezium_tail_invariantaudit",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "AutonomousML_SagaOutboxRelay",
            220,
            5,
            1.3,
            73.8,
            "SagaOutboxRelayInvariantAudit_cdc_debezium_tail_Probe_074"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_075",
            "choreography_hop_failoverdrill",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "StreamIngest_SagaOutboxRelay",
            50,
            1,
            1.45,
            92.4,
            "SagaOutboxRelayFailoverDrill_choreography_hop_Probe_075"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_076",
            "transactional_outbox_productiontrace",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "FinTechLedger_SagaOutboxRelay",
            68,
            2,
            1.6,
            89.4,
            "SagaOutboxRelayProductionTrace_transactional_outbox_Probe_076"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_077",
            "compensating_action_baseline",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "EdgeSecurity_SagaOutboxRelay",
            100,
            3,
            1.75,
            94.5,
            "SagaOutboxRelayBaseline_compensating_action_Probe_077"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_078",
            "idempotency_key_streamingload",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "CorePlatform_SagaOutboxRelay",
            138,
            4,
            1.9,
            89.8,
            "SagaOutboxRelayStreamingLoad_idempotency_key_Probe_078"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_079",
            "cdc_debezium_tail_scaleout",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "AutonomousML_SagaOutboxRelay",
            180,
            5,
            2.05,
            83.9,
            "SagaOutboxRelayScaleOut_cdc_debezium_tail_Probe_079"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_080",
            "choreography_hop_latencybudget",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "StreamIngest_SagaOutboxRelay",
            250,
            1,
            2.2,
            75.2,
            "SagaOutboxRelayLatencyBudget_choreography_hop_Probe_080"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_081",
            "transactional_outbox_memoryceiling",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "FinTechLedger_SagaOutboxRelay",
            80,
            2,
            1.0,
            93.8,
            "SagaOutboxRelayMemoryCeiling_transactional_outbox_Probe_081"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_082",
            "compensating_action_regressioncheck",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "EdgeSecurity_SagaOutboxRelay",
            98,
            3,
            1.15,
            90.8,
            "SagaOutboxRelayRegressionCheck_compensating_action_Probe_082"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_083",
            "idempotency_key_zerodowntime",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "CorePlatform_SagaOutboxRelay",
            130,
            4,
            1.3,
            86.1,
            "SagaOutboxRelayZeroDowntime_idempotency_key_Probe_083"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_084",
            "cdc_debezium_tail_staffreview",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "AutonomousML_SagaOutboxRelay",
            168,
            5,
            1.45,
            91.2,
            "SagaOutboxRelayStaffReview_cdc_debezium_tail_Probe_084"
        ));
        return batch;
    }

    private static List<SagaOutboxRelayScenarioSpec> loadPhaseFiveEntries() {
        List<SagaOutboxRelayScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_085",
            "choreography_hop_regressioncheck",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            190,
            1,
            1.6,
            78.0,
            "SagaOutboxRelayRegressionCheck_choreography_hop_Probe_085"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_086",
            "transactional_outbox_zerodowntime",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            20,
            2,
            1.75,
            96.0,
            "SagaOutboxRelayZeroDowntime_transactional_outbox_Probe_086"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_087",
            "compensating_action_staffreview",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            38,
            3,
            1.9,
            93.6,
            "SagaOutboxRelayStaffReview_compensating_action_Probe_087"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_088",
            "idempotency_key_edgeboundary",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            70,
            4,
            2.05,
            88.9,
            "SagaOutboxRelayEdgeBoundary_idempotency_key_Probe_088"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_089",
            "cdc_debezium_tail_faultrecovery",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            108,
            5,
            2.2,
            84.2,
            "SagaOutboxRelayFaultRecovery_cdc_debezium_tail_Probe_089"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_090",
            "choreography_hop_shardrebalance",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            150,
            1,
            1.0,
            78.3,
            "SagaOutboxRelayShardRebalance_choreography_hop_Probe_090"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_091",
            "transactional_outbox_lockcontention",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            220,
            2,
            1.15,
            79.4,
            "SagaOutboxRelayLockContention_transactional_outbox_Probe_091"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_092",
            "compensating_action_invariantaudit",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            50,
            3,
            1.3,
            96.0,
            "SagaOutboxRelayInvariantAudit_compensating_action_Probe_092"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_093",
            "idempotency_key_failoverdrill",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            68,
            4,
            1.45,
            95.0,
            "SagaOutboxRelayFailoverDrill_idempotency_key_Probe_093"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_094",
            "cdc_debezium_tail_productiontrace",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            100,
            5,
            1.6,
            90.3,
            "SagaOutboxRelayProductionTrace_cdc_debezium_tail_Probe_094"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_095",
            "choreography_hop_baseline",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            138,
            1,
            1.75,
            85.6,
            "SagaOutboxRelayBaseline_choreography_hop_Probe_095"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_096",
            "transactional_outbox_streamingload",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            180,
            2,
            1.9,
            79.7,
            "SagaOutboxRelayStreamingLoad_transactional_outbox_Probe_096"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_097",
            "compensating_action_scaleout",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            250,
            3,
            2.05,
            71.0,
            "SagaOutboxRelayScaleOut_compensating_action_Probe_097"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_098",
            "idempotency_key_latencybudget",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            80,
            4,
            2.2,
            96.0,
            "SagaOutboxRelayLatencyBudget_idempotency_key_Probe_098"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_099",
            "cdc_debezium_tail_memoryceiling",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            98,
            5,
            1.0,
            96.0,
            "SagaOutboxRelayMemoryCeiling_cdc_debezium_tail_Probe_099"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_100",
            "choreography_hop_regressioncheck",
            "O_N_LINEAR_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            130,
            1,
            1.15,
            91.7,
            "SagaOutboxRelayRegressionCheck_choreography_hop_Probe_100"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_transactional_outbox_101",
            "transactional_outbox_zerodowntime",
            "O_N_LOG_N_SAGAOUTBOXRELAY",
            "DevProductivity_SagaOutboxRelay",
            168,
            2,
            1.3,
            87.0,
            "SagaOutboxRelayZeroDowntime_transactional_outbox_Probe_101"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_compensating_action_102",
            "compensating_action_staffreview",
            "O_N_SQRT_N_SAGAOUTBOXRELAY",
            "RealTimeAds_SagaOutboxRelay",
            125,
            3,
            1.45,
            81.1,
            "SagaOutboxRelayStaffReview_compensating_action_Probe_102"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_idempotency_key_103",
            "idempotency_key_edgeboundary",
            "O_N_2_QUAD_SAGAOUTBOXRELAY",
            "DistributedKV_SagaOutboxRelay",
            195,
            4,
            1.6,
            72.4,
            "SagaOutboxRelayEdgeBoundary_idempotency_key_Probe_103"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_cdc_debezium_tail_104",
            "cdc_debezium_tail_faultrecovery",
            "O_1_CONST_SAGAOUTBOXRELAY",
            "CloudInfra_SagaOutboxRelay",
            25,
            5,
            1.75,
            91.0,
            "SagaOutboxRelayFaultRecovery_cdc_debezium_tail_Probe_104"
        ));
        batch.add(new SagaOutboxRelayScenarioSpec(
            "saga_outbox_relay_choreography_hop_105",
            "choreography_hop_shardrebalance",
            "O_LOG_N_SAGAOUTBOXRELAY",
            "HyperScaleDB_SagaOutboxRelay",
            43,
            1,
            1.9,
            96.0,
            "SagaOutboxRelayShardRebalance_choreography_hop_Probe_105"
        ));
        return batch;
    }

    public double computeSagaOutboxRelayTransactionalOutboxMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SagaOutboxRelay.transactional_outbox");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSagaOutboxRelayCompensatingActionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SagaOutboxRelay.compensating_action");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSagaOutboxRelayIdempotencyKeyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SagaOutboxRelay.idempotency_key");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSagaOutboxRelayCdcDebeziumTailMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SagaOutboxRelay.cdc_debezium_tail");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSagaOutboxRelayChoreographyHopMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SagaOutboxRelay.choreography_hop");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
