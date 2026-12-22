package com.skillforge.curriculum.jvmtuning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class NettyZeroCopyIoCurriculumModule {

    public record NettyZeroCopyIoScenarioSpec(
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

    public record NettyZeroCopyIoEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<NettyZeroCopyIoScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, NettyZeroCopyIoScenarioSpec> registryIndex = new LinkedHashMap<>();

    public NettyZeroCopyIoCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<NettyZeroCopyIoScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public NettyZeroCopyIoEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<NettyZeroCopyIoScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new NettyZeroCopyIoEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<NettyZeroCopyIoScenarioSpec> loadPhaseOneEntries() {
        List<NettyZeroCopyIoScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_001",
            "epoll_eventloop_edgeboundary",
            "O_LOG_N_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            33,
            2,
            1.15,
            96.0,
            "NettyZeroCopyIoEdgeBoundary_epoll_eventloop_Probe_001"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_002",
            "direct_bytebuf_pool_faultrecovery",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            65,
            3,
            1.3,
            91.7,
            "NettyZeroCopyIoFaultRecovery_direct_bytebuf_pool_Probe_002"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_003",
            "write_coalesce_shardrebalance",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            103,
            4,
            1.45,
            87.0,
            "NettyZeroCopyIoShardRebalance_write_coalesce_Probe_003"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_004",
            "water_mark_flush_lockcontention",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            145,
            5,
            1.6,
            81.1,
            "NettyZeroCopyIoLockContention_water_mark_flush_Probe_004"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_005",
            "splice_sendfile_invariantaudit",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            215,
            1,
            1.75,
            72.4,
            "NettyZeroCopyIoInvariantAudit_splice_sendfile_Probe_005"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_006",
            "epoll_eventloop_failoverdrill",
            "O_1_CONST_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            45,
            2,
            1.9,
            91.0,
            "NettyZeroCopyIoFailoverDrill_epoll_eventloop_Probe_006"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_007",
            "direct_bytebuf_pool_productiontrace",
            "O_LOG_N_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            63,
            3,
            2.05,
            96.0,
            "NettyZeroCopyIoProductionTrace_direct_bytebuf_pool_Probe_007"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_008",
            "write_coalesce_baseline",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            95,
            4,
            2.2,
            93.1,
            "NettyZeroCopyIoBaseline_write_coalesce_Probe_008"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_009",
            "water_mark_flush_streamingload",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            133,
            5,
            1.0,
            88.4,
            "NettyZeroCopyIoStreamingLoad_water_mark_flush_Probe_009"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_010",
            "splice_sendfile_scaleout",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            175,
            1,
            1.15,
            82.5,
            "NettyZeroCopyIoScaleOut_splice_sendfile_Probe_010"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_011",
            "epoll_eventloop_latencybudget",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            245,
            2,
            1.3,
            73.8,
            "NettyZeroCopyIoLatencyBudget_epoll_eventloop_Probe_011"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_012",
            "direct_bytebuf_pool_memoryceiling",
            "O_1_CONST_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            75,
            3,
            1.45,
            92.4,
            "NettyZeroCopyIoMemoryCeiling_direct_bytebuf_pool_Probe_012"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_013",
            "write_coalesce_regressioncheck",
            "O_LOG_N_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            93,
            4,
            1.6,
            89.4,
            "NettyZeroCopyIoRegressionCheck_write_coalesce_Probe_013"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_014",
            "water_mark_flush_zerodowntime",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            125,
            5,
            1.75,
            94.5,
            "NettyZeroCopyIoZeroDowntime_water_mark_flush_Probe_014"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_015",
            "splice_sendfile_staffreview",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            163,
            1,
            1.9,
            89.8,
            "NettyZeroCopyIoStaffReview_splice_sendfile_Probe_015"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_016",
            "epoll_eventloop_edgeboundary",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            205,
            2,
            2.05,
            83.9,
            "NettyZeroCopyIoEdgeBoundary_epoll_eventloop_Probe_016"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_017",
            "direct_bytebuf_pool_faultrecovery",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            190,
            3,
            2.2,
            75.2,
            "NettyZeroCopyIoFaultRecovery_direct_bytebuf_pool_Probe_017"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_018",
            "write_coalesce_shardrebalance",
            "O_1_CONST_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            20,
            4,
            1.0,
            93.8,
            "NettyZeroCopyIoShardRebalance_write_coalesce_Probe_018"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_019",
            "water_mark_flush_lockcontention",
            "O_LOG_N_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            38,
            5,
            1.15,
            90.8,
            "NettyZeroCopyIoLockContention_water_mark_flush_Probe_019"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_020",
            "splice_sendfile_invariantaudit",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            70,
            1,
            1.3,
            86.1,
            "NettyZeroCopyIoInvariantAudit_splice_sendfile_Probe_020"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_021",
            "epoll_eventloop_failoverdrill",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            108,
            2,
            1.45,
            91.2,
            "NettyZeroCopyIoFailoverDrill_epoll_eventloop_Probe_021"
        ));
        return batch;
    }

    private static List<NettyZeroCopyIoScenarioSpec> loadPhaseTwoEntries() {
        List<NettyZeroCopyIoScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_022",
            "direct_bytebuf_pool_lockcontention",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "FinTechLedger_NettyZeroCopyIo",
            215,
            3,
            1.6,
            78.0,
            "NettyZeroCopyIoLockContention_direct_bytebuf_pool_Probe_022"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_023",
            "write_coalesce_invariantaudit",
            "O_1_CONST_NETTYZEROCOPYIO",
            "EdgeSecurity_NettyZeroCopyIo",
            45,
            4,
            1.75,
            96.0,
            "NettyZeroCopyIoInvariantAudit_write_coalesce_Probe_023"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_024",
            "water_mark_flush_failoverdrill",
            "O_LOG_N_NETTYZEROCOPYIO",
            "CorePlatform_NettyZeroCopyIo",
            63,
            5,
            1.9,
            93.6,
            "NettyZeroCopyIoFailoverDrill_water_mark_flush_Probe_024"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_025",
            "splice_sendfile_productiontrace",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "AutonomousML_NettyZeroCopyIo",
            95,
            1,
            2.05,
            88.9,
            "NettyZeroCopyIoProductionTrace_splice_sendfile_Probe_025"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_026",
            "epoll_eventloop_baseline",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "StreamIngest_NettyZeroCopyIo",
            133,
            2,
            2.2,
            84.2,
            "NettyZeroCopyIoBaseline_epoll_eventloop_Probe_026"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_027",
            "direct_bytebuf_pool_streamingload",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "FinTechLedger_NettyZeroCopyIo",
            175,
            3,
            1.0,
            78.3,
            "NettyZeroCopyIoStreamingLoad_direct_bytebuf_pool_Probe_027"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_028",
            "write_coalesce_scaleout",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "EdgeSecurity_NettyZeroCopyIo",
            245,
            4,
            1.15,
            79.4,
            "NettyZeroCopyIoScaleOut_write_coalesce_Probe_028"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_029",
            "water_mark_flush_latencybudget",
            "O_1_CONST_NETTYZEROCOPYIO",
            "CorePlatform_NettyZeroCopyIo",
            75,
            5,
            1.3,
            96.0,
            "NettyZeroCopyIoLatencyBudget_water_mark_flush_Probe_029"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_030",
            "splice_sendfile_memoryceiling",
            "O_LOG_N_NETTYZEROCOPYIO",
            "AutonomousML_NettyZeroCopyIo",
            93,
            1,
            1.45,
            95.0,
            "NettyZeroCopyIoMemoryCeiling_splice_sendfile_Probe_030"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_031",
            "epoll_eventloop_regressioncheck",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "StreamIngest_NettyZeroCopyIo",
            125,
            2,
            1.6,
            90.3,
            "NettyZeroCopyIoRegressionCheck_epoll_eventloop_Probe_031"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_032",
            "direct_bytebuf_pool_zerodowntime",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "FinTechLedger_NettyZeroCopyIo",
            163,
            3,
            1.75,
            85.6,
            "NettyZeroCopyIoZeroDowntime_direct_bytebuf_pool_Probe_032"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_033",
            "write_coalesce_staffreview",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "EdgeSecurity_NettyZeroCopyIo",
            205,
            4,
            1.9,
            79.7,
            "NettyZeroCopyIoStaffReview_write_coalesce_Probe_033"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_034",
            "water_mark_flush_edgeboundary",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "CorePlatform_NettyZeroCopyIo",
            190,
            5,
            2.05,
            71.0,
            "NettyZeroCopyIoEdgeBoundary_water_mark_flush_Probe_034"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_035",
            "splice_sendfile_faultrecovery",
            "O_1_CONST_NETTYZEROCOPYIO",
            "AutonomousML_NettyZeroCopyIo",
            20,
            1,
            2.2,
            96.0,
            "NettyZeroCopyIoFaultRecovery_splice_sendfile_Probe_035"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_036",
            "epoll_eventloop_shardrebalance",
            "O_LOG_N_NETTYZEROCOPYIO",
            "StreamIngest_NettyZeroCopyIo",
            38,
            2,
            1.0,
            96.0,
            "NettyZeroCopyIoShardRebalance_epoll_eventloop_Probe_036"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_037",
            "direct_bytebuf_pool_lockcontention",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "FinTechLedger_NettyZeroCopyIo",
            70,
            3,
            1.15,
            91.7,
            "NettyZeroCopyIoLockContention_direct_bytebuf_pool_Probe_037"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_038",
            "write_coalesce_invariantaudit",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "EdgeSecurity_NettyZeroCopyIo",
            108,
            4,
            1.3,
            87.0,
            "NettyZeroCopyIoInvariantAudit_write_coalesce_Probe_038"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_039",
            "water_mark_flush_failoverdrill",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "CorePlatform_NettyZeroCopyIo",
            150,
            5,
            1.45,
            81.1,
            "NettyZeroCopyIoFailoverDrill_water_mark_flush_Probe_039"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_040",
            "splice_sendfile_productiontrace",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "AutonomousML_NettyZeroCopyIo",
            220,
            1,
            1.6,
            72.4,
            "NettyZeroCopyIoProductionTrace_splice_sendfile_Probe_040"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_041",
            "epoll_eventloop_baseline",
            "O_1_CONST_NETTYZEROCOPYIO",
            "StreamIngest_NettyZeroCopyIo",
            50,
            2,
            1.75,
            91.0,
            "NettyZeroCopyIoBaseline_epoll_eventloop_Probe_041"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_042",
            "direct_bytebuf_pool_streamingload",
            "O_LOG_N_NETTYZEROCOPYIO",
            "FinTechLedger_NettyZeroCopyIo",
            68,
            3,
            1.9,
            96.0,
            "NettyZeroCopyIoStreamingLoad_direct_bytebuf_pool_Probe_042"
        ));
        return batch;
    }

    private static List<NettyZeroCopyIoScenarioSpec> loadPhaseThreeEntries() {
        List<NettyZeroCopyIoScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_043",
            "write_coalesce_productiontrace",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            133,
            4,
            2.05,
            89.8,
            "NettyZeroCopyIoProductionTrace_write_coalesce_Probe_043"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_044",
            "water_mark_flush_baseline",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            175,
            5,
            2.2,
            83.9,
            "NettyZeroCopyIoBaseline_water_mark_flush_Probe_044"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_045",
            "splice_sendfile_streamingload",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            245,
            1,
            1.0,
            75.2,
            "NettyZeroCopyIoStreamingLoad_splice_sendfile_Probe_045"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_046",
            "epoll_eventloop_scaleout",
            "O_1_CONST_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            75,
            2,
            1.15,
            93.8,
            "NettyZeroCopyIoScaleOut_epoll_eventloop_Probe_046"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_047",
            "direct_bytebuf_pool_latencybudget",
            "O_LOG_N_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            93,
            3,
            1.3,
            90.8,
            "NettyZeroCopyIoLatencyBudget_direct_bytebuf_pool_Probe_047"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_048",
            "write_coalesce_memoryceiling",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            125,
            4,
            1.45,
            86.1,
            "NettyZeroCopyIoMemoryCeiling_write_coalesce_Probe_048"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_049",
            "water_mark_flush_regressioncheck",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            163,
            5,
            1.6,
            91.2,
            "NettyZeroCopyIoRegressionCheck_water_mark_flush_Probe_049"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_050",
            "splice_sendfile_zerodowntime",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            205,
            1,
            1.75,
            85.3,
            "NettyZeroCopyIoZeroDowntime_splice_sendfile_Probe_050"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_051",
            "epoll_eventloop_staffreview",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            190,
            2,
            1.9,
            76.6,
            "NettyZeroCopyIoStaffReview_epoll_eventloop_Probe_051"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_052",
            "direct_bytebuf_pool_edgeboundary",
            "O_1_CONST_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            20,
            3,
            2.05,
            95.2,
            "NettyZeroCopyIoEdgeBoundary_direct_bytebuf_pool_Probe_052"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_053",
            "write_coalesce_faultrecovery",
            "O_LOG_N_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            38,
            4,
            2.2,
            92.2,
            "NettyZeroCopyIoFaultRecovery_write_coalesce_Probe_053"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_054",
            "water_mark_flush_shardrebalance",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            70,
            5,
            1.0,
            87.5,
            "NettyZeroCopyIoShardRebalance_water_mark_flush_Probe_054"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_055",
            "splice_sendfile_lockcontention",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            108,
            1,
            1.15,
            82.8,
            "NettyZeroCopyIoLockContention_splice_sendfile_Probe_055"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_056",
            "epoll_eventloop_invariantaudit",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            150,
            2,
            1.3,
            86.7,
            "NettyZeroCopyIoInvariantAudit_epoll_eventloop_Probe_056"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_057",
            "direct_bytebuf_pool_failoverdrill",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            220,
            3,
            1.45,
            78.0,
            "NettyZeroCopyIoFailoverDrill_direct_bytebuf_pool_Probe_057"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_058",
            "write_coalesce_productiontrace",
            "O_1_CONST_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            50,
            4,
            1.6,
            96.0,
            "NettyZeroCopyIoProductionTrace_write_coalesce_Probe_058"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_059",
            "water_mark_flush_baseline",
            "O_LOG_N_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            68,
            5,
            1.75,
            93.6,
            "NettyZeroCopyIoBaseline_water_mark_flush_Probe_059"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_060",
            "splice_sendfile_streamingload",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            100,
            1,
            1.9,
            88.9,
            "NettyZeroCopyIoStreamingLoad_splice_sendfile_Probe_060"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_061",
            "epoll_eventloop_scaleout",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            138,
            2,
            2.05,
            84.2,
            "NettyZeroCopyIoScaleOut_epoll_eventloop_Probe_061"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_062",
            "direct_bytebuf_pool_latencybudget",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            180,
            3,
            2.2,
            78.3,
            "NettyZeroCopyIoLatencyBudget_direct_bytebuf_pool_Probe_062"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_063",
            "write_coalesce_memoryceiling",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            250,
            4,
            1.0,
            79.4,
            "NettyZeroCopyIoMemoryCeiling_write_coalesce_Probe_063"
        ));
        return batch;
    }

    private static List<NettyZeroCopyIoScenarioSpec> loadPhaseFourEntries() {
        List<NettyZeroCopyIoScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_064",
            "water_mark_flush_scaleout",
            "O_LOG_N_NETTYZEROCOPYIO",
            "AutonomousML_NettyZeroCopyIo",
            93,
            5,
            1.15,
            96.0,
            "NettyZeroCopyIoScaleOut_water_mark_flush_Probe_064"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_065",
            "splice_sendfile_latencybudget",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "StreamIngest_NettyZeroCopyIo",
            125,
            1,
            1.3,
            91.7,
            "NettyZeroCopyIoLatencyBudget_splice_sendfile_Probe_065"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_066",
            "epoll_eventloop_memoryceiling",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "FinTechLedger_NettyZeroCopyIo",
            163,
            2,
            1.45,
            87.0,
            "NettyZeroCopyIoMemoryCeiling_epoll_eventloop_Probe_066"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_067",
            "direct_bytebuf_pool_regressioncheck",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "EdgeSecurity_NettyZeroCopyIo",
            205,
            3,
            1.6,
            81.1,
            "NettyZeroCopyIoRegressionCheck_direct_bytebuf_pool_Probe_067"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_068",
            "write_coalesce_zerodowntime",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "CorePlatform_NettyZeroCopyIo",
            190,
            4,
            1.75,
            72.4,
            "NettyZeroCopyIoZeroDowntime_write_coalesce_Probe_068"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_069",
            "water_mark_flush_staffreview",
            "O_1_CONST_NETTYZEROCOPYIO",
            "AutonomousML_NettyZeroCopyIo",
            20,
            5,
            1.9,
            91.0,
            "NettyZeroCopyIoStaffReview_water_mark_flush_Probe_069"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_070",
            "splice_sendfile_edgeboundary",
            "O_LOG_N_NETTYZEROCOPYIO",
            "StreamIngest_NettyZeroCopyIo",
            38,
            1,
            2.05,
            96.0,
            "NettyZeroCopyIoEdgeBoundary_splice_sendfile_Probe_070"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_071",
            "epoll_eventloop_faultrecovery",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "FinTechLedger_NettyZeroCopyIo",
            70,
            2,
            2.2,
            93.1,
            "NettyZeroCopyIoFaultRecovery_epoll_eventloop_Probe_071"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_072",
            "direct_bytebuf_pool_shardrebalance",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "EdgeSecurity_NettyZeroCopyIo",
            108,
            3,
            1.0,
            88.4,
            "NettyZeroCopyIoShardRebalance_direct_bytebuf_pool_Probe_072"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_073",
            "write_coalesce_lockcontention",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "CorePlatform_NettyZeroCopyIo",
            150,
            4,
            1.15,
            82.5,
            "NettyZeroCopyIoLockContention_write_coalesce_Probe_073"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_074",
            "water_mark_flush_invariantaudit",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "AutonomousML_NettyZeroCopyIo",
            220,
            5,
            1.3,
            73.8,
            "NettyZeroCopyIoInvariantAudit_water_mark_flush_Probe_074"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_075",
            "splice_sendfile_failoverdrill",
            "O_1_CONST_NETTYZEROCOPYIO",
            "StreamIngest_NettyZeroCopyIo",
            50,
            1,
            1.45,
            92.4,
            "NettyZeroCopyIoFailoverDrill_splice_sendfile_Probe_075"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_076",
            "epoll_eventloop_productiontrace",
            "O_LOG_N_NETTYZEROCOPYIO",
            "FinTechLedger_NettyZeroCopyIo",
            68,
            2,
            1.6,
            89.4,
            "NettyZeroCopyIoProductionTrace_epoll_eventloop_Probe_076"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_077",
            "direct_bytebuf_pool_baseline",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "EdgeSecurity_NettyZeroCopyIo",
            100,
            3,
            1.75,
            94.5,
            "NettyZeroCopyIoBaseline_direct_bytebuf_pool_Probe_077"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_078",
            "write_coalesce_streamingload",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "CorePlatform_NettyZeroCopyIo",
            138,
            4,
            1.9,
            89.8,
            "NettyZeroCopyIoStreamingLoad_write_coalesce_Probe_078"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_079",
            "water_mark_flush_scaleout",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "AutonomousML_NettyZeroCopyIo",
            180,
            5,
            2.05,
            83.9,
            "NettyZeroCopyIoScaleOut_water_mark_flush_Probe_079"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_080",
            "splice_sendfile_latencybudget",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "StreamIngest_NettyZeroCopyIo",
            250,
            1,
            2.2,
            75.2,
            "NettyZeroCopyIoLatencyBudget_splice_sendfile_Probe_080"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_081",
            "epoll_eventloop_memoryceiling",
            "O_1_CONST_NETTYZEROCOPYIO",
            "FinTechLedger_NettyZeroCopyIo",
            80,
            2,
            1.0,
            93.8,
            "NettyZeroCopyIoMemoryCeiling_epoll_eventloop_Probe_081"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_082",
            "direct_bytebuf_pool_regressioncheck",
            "O_LOG_N_NETTYZEROCOPYIO",
            "EdgeSecurity_NettyZeroCopyIo",
            98,
            3,
            1.15,
            90.8,
            "NettyZeroCopyIoRegressionCheck_direct_bytebuf_pool_Probe_082"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_083",
            "write_coalesce_zerodowntime",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "CorePlatform_NettyZeroCopyIo",
            130,
            4,
            1.3,
            86.1,
            "NettyZeroCopyIoZeroDowntime_write_coalesce_Probe_083"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_084",
            "water_mark_flush_staffreview",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "AutonomousML_NettyZeroCopyIo",
            168,
            5,
            1.45,
            91.2,
            "NettyZeroCopyIoStaffReview_water_mark_flush_Probe_084"
        ));
        return batch;
    }

    private static List<NettyZeroCopyIoScenarioSpec> loadPhaseFiveEntries() {
        List<NettyZeroCopyIoScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_085",
            "splice_sendfile_regressioncheck",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            190,
            1,
            1.6,
            78.0,
            "NettyZeroCopyIoRegressionCheck_splice_sendfile_Probe_085"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_086",
            "epoll_eventloop_zerodowntime",
            "O_1_CONST_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            20,
            2,
            1.75,
            96.0,
            "NettyZeroCopyIoZeroDowntime_epoll_eventloop_Probe_086"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_087",
            "direct_bytebuf_pool_staffreview",
            "O_LOG_N_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            38,
            3,
            1.9,
            93.6,
            "NettyZeroCopyIoStaffReview_direct_bytebuf_pool_Probe_087"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_088",
            "write_coalesce_edgeboundary",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            70,
            4,
            2.05,
            88.9,
            "NettyZeroCopyIoEdgeBoundary_write_coalesce_Probe_088"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_089",
            "water_mark_flush_faultrecovery",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            108,
            5,
            2.2,
            84.2,
            "NettyZeroCopyIoFaultRecovery_water_mark_flush_Probe_089"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_090",
            "splice_sendfile_shardrebalance",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            150,
            1,
            1.0,
            78.3,
            "NettyZeroCopyIoShardRebalance_splice_sendfile_Probe_090"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_091",
            "epoll_eventloop_lockcontention",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            220,
            2,
            1.15,
            79.4,
            "NettyZeroCopyIoLockContention_epoll_eventloop_Probe_091"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_092",
            "direct_bytebuf_pool_invariantaudit",
            "O_1_CONST_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            50,
            3,
            1.3,
            96.0,
            "NettyZeroCopyIoInvariantAudit_direct_bytebuf_pool_Probe_092"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_093",
            "write_coalesce_failoverdrill",
            "O_LOG_N_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            68,
            4,
            1.45,
            95.0,
            "NettyZeroCopyIoFailoverDrill_write_coalesce_Probe_093"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_094",
            "water_mark_flush_productiontrace",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            100,
            5,
            1.6,
            90.3,
            "NettyZeroCopyIoProductionTrace_water_mark_flush_Probe_094"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_095",
            "splice_sendfile_baseline",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            138,
            1,
            1.75,
            85.6,
            "NettyZeroCopyIoBaseline_splice_sendfile_Probe_095"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_096",
            "epoll_eventloop_streamingload",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            180,
            2,
            1.9,
            79.7,
            "NettyZeroCopyIoStreamingLoad_epoll_eventloop_Probe_096"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_097",
            "direct_bytebuf_pool_scaleout",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            250,
            3,
            2.05,
            71.0,
            "NettyZeroCopyIoScaleOut_direct_bytebuf_pool_Probe_097"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_098",
            "write_coalesce_latencybudget",
            "O_1_CONST_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            80,
            4,
            2.2,
            96.0,
            "NettyZeroCopyIoLatencyBudget_write_coalesce_Probe_098"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_099",
            "water_mark_flush_memoryceiling",
            "O_LOG_N_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            98,
            5,
            1.0,
            96.0,
            "NettyZeroCopyIoMemoryCeiling_water_mark_flush_Probe_099"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_100",
            "splice_sendfile_regressioncheck",
            "O_N_LINEAR_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            130,
            1,
            1.15,
            91.7,
            "NettyZeroCopyIoRegressionCheck_splice_sendfile_Probe_100"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_epoll_eventloop_101",
            "epoll_eventloop_zerodowntime",
            "O_N_LOG_N_NETTYZEROCOPYIO",
            "DevProductivity_NettyZeroCopyIo",
            168,
            2,
            1.3,
            87.0,
            "NettyZeroCopyIoZeroDowntime_epoll_eventloop_Probe_101"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_direct_bytebuf_pool_102",
            "direct_bytebuf_pool_staffreview",
            "O_N_SQRT_N_NETTYZEROCOPYIO",
            "RealTimeAds_NettyZeroCopyIo",
            125,
            3,
            1.45,
            81.1,
            "NettyZeroCopyIoStaffReview_direct_bytebuf_pool_Probe_102"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_write_coalesce_103",
            "write_coalesce_edgeboundary",
            "O_N_2_QUAD_NETTYZEROCOPYIO",
            "DistributedKV_NettyZeroCopyIo",
            195,
            4,
            1.6,
            72.4,
            "NettyZeroCopyIoEdgeBoundary_write_coalesce_Probe_103"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_water_mark_flush_104",
            "water_mark_flush_faultrecovery",
            "O_1_CONST_NETTYZEROCOPYIO",
            "CloudInfra_NettyZeroCopyIo",
            25,
            5,
            1.75,
            91.0,
            "NettyZeroCopyIoFaultRecovery_water_mark_flush_Probe_104"
        ));
        batch.add(new NettyZeroCopyIoScenarioSpec(
            "netty_zero_copy_io_splice_sendfile_105",
            "splice_sendfile_shardrebalance",
            "O_LOG_N_NETTYZEROCOPYIO",
            "HyperScaleDB_NettyZeroCopyIo",
            43,
            1,
            1.9,
            96.0,
            "NettyZeroCopyIoShardRebalance_splice_sendfile_Probe_105"
        ));
        return batch;
    }

    public double computeNettyZeroCopyIoEpollEventloopMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NettyZeroCopyIo.epoll_eventloop");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNettyZeroCopyIoDirectBytebufPoolMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NettyZeroCopyIo.direct_bytebuf_pool");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNettyZeroCopyIoWriteCoalesceMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NettyZeroCopyIo.write_coalesce");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNettyZeroCopyIoWaterMarkFlushMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NettyZeroCopyIo.water_mark_flush");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNettyZeroCopyIoSpliceSendfileMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NettyZeroCopyIo.splice_sendfile");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
