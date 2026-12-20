<!--
  The side list of an artifact editor (the glossary, the use cases), one row per artifact.

  What each row shows comes from the editor's view use case, its "Search results display strategy":
  the use case list names "UC ID and Name", so it passes show-key and a row reads

    UC-create-use-case            (small grey line)
    Create a use case   [Locked]

  while the glossary names "Term, Definition", so a row there is the term alone: "Diagnostic score".
  The order is that use case's "Sort criteria", asked of the server by the page that loads the items,
  never sorted here. A name wraps up to three lines, then ends in an ellipsis with the full name as a
  tooltip, because a title can be 1,000 characters. The convention: docs/design/architectural-design.md,
  Architectural conventions, "Side lists".
-->
<template>
  <el-menu ref="menu" class="artifact-sidebar-list" :default-active="activeIndex" @select="select">
    <el-menu-item v-for="item in items" :key="item.id" :index="String(item.id)">
      <div class="row">
        <span v-if="showKey" class="key">{{ item.artifactKey }}</span>
        <div class="title-row">
          <span class="title" :title="item.title">{{ item.title }}</span>
          <slot name="tags" :item="item" />
        </div>
      </div>
    </el-menu-item>
  </el-menu>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import type { MenuInstance } from 'element-plus'

export interface ArtifactSidebarItem {
  id?: number
  artifactKey?: string | null
  title: string
}

const props = defineProps<{
  items: ArtifactSidebarItem[]
  activeId: number | null
  showKey?: boolean
}>()

const emit = defineEmits<{ select: [id: number] }>()

const menu = ref<MenuInstance>()
const activeIndex = computed(() => String(props.activeId || ''))

function select(index: string) {
  emit('select', Number(index))
}

// The menu highlights a clicked row at once. A page that refuses the move (the student stays on use case 7
// rather than leave unsaved edits for use case 9) calls this to put the highlight back on 7, because
// activeId never changed and so the menu was never told.
function restoreActive() {
  menu.value?.updateActiveIndex(activeIndex.value)
}

defineExpose({ restoreActive })
</script>

<style scoped>
.artifact-sidebar-list {
  border-right: none;
}

/* Element Plus gives a menu item a fixed height; a row here grows with its name. */
.artifact-sidebar-list :deep(.el-menu-item) {
  height: auto;
  min-height: 44px;
  padding-top: 10px;
  padding-bottom: 10px;
  line-height: 1.4;
}

/* Wrapping is set here, not on the menu item: Element Plus's nowrap on a vertical menu's item
   (.el-menu--vertical:not(.el-menu--collapse):not(.el-menu--popup-container) .el-menu-item) outranks any
   override of ours there, and the row's own value is what its text inherits. */
.row {
  display: flex;
  flex-direction: column;
  width: 100%;
  min-width: 0;
  white-space: normal;
}

.key {
  font-size: 12px;
  color: #6b7280;
  overflow-wrap: anywhere;
}

.title-row {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 6px;
}

.title {
  font-weight: 600;
  min-width: 0;
  overflow-wrap: anywhere;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 3;
  line-clamp: 3;
  overflow: hidden;
}

.title-row :deep(.el-tag) {
  flex-shrink: 0;
}
</style>
