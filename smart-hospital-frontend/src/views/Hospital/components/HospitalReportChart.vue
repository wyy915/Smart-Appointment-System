<template>
    <div ref="chartRef" class="hospital-report-chart" :style="{ height }"></div>
</template>

<script setup lang="ts">
    import { onBeforeUnmount, onMounted, ref, watch } from 'vue';
    import * as echarts from 'echarts/core';
    import type { EChartsOption } from 'echarts';
    import { TooltipComponent, GridComponent, LegendComponent } from 'echarts/components';
    import { LineChart, BarChart } from 'echarts/charts';
    import { CanvasRenderer } from 'echarts/renderers';

    echarts.use([TooltipComponent, GridComponent, LegendComponent, LineChart, BarChart, CanvasRenderer]);

    const props = withDefaults(defineProps<{
        option: EChartsOption
        height?: string
    }>(), {
        height: '320px'
    });

    const chartRef = ref<HTMLDivElement | null>(null);
    let chartInstance: echarts.ECharts | null = null;

    const renderChart = () => {
        if (!chartRef.value) return;
        if (!chartInstance) {
            chartInstance = echarts.init(chartRef.value);
        }
        chartInstance.setOption(props.option, true);
    };

    const handleResize = () => {
        chartInstance?.resize();
    };

    onMounted(() => {
        renderChart();
        window.addEventListener('resize', handleResize);
    });

    watch(() => props.option, renderChart, { deep: true });

    onBeforeUnmount(() => {
        window.removeEventListener('resize', handleResize);
        chartInstance?.dispose();
        chartInstance = null;
    });
</script>

<style lang="scss" scoped>
.hospital-report-chart {
    width: 100%;
}
</style>
