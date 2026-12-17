<template>
  <div>
    <el-card class="page-container">
      <template #header>
        <div class="header">
          <span>Home</span>
        </div>
      </template>
      <div class="content">
        <p>Welcome to Project Pulse!</p>
        <p>
          As a student, you are required to submit weekly activities and peer evaluations, and to
          write your team's requirements.
        </p>
        <div class="cards">
          <el-card>
            <template #header>
              <div class="card-header">
                <span>Weekly Activity Reports</span>
              </div>
            </template>
            <div>
              Click "My Activities" to add your weekly activities.
              <ul>
                <li>You can add several activities for the week.</li>
                <li>Be specific about the activity name and description.</li>
                <li>
                  Remember to update the actual hours spent on one activity and the activity's
                  status.
                </li>
              </ul>
            </div>
            <div>
              Click "Team's Activities" to view your teammates' activities.
              <ul>
                <li>
                  You can comment on your teammates' activities by clicking the
                  <el-icon color="#66b1ff"><Comment /></el-icon> icon.
                </li>
                <li>
                  Being familiar with your team's activities is important for peer evaluations.
                </li>
              </ul>
            </div>
          </el-card>

          <el-card>
            <template #header>
              <div class="card-header">
                <span>Peer Evaluations</span>
              </div>
            </template>
            <div>
              Click "Submit Evaluations" to evaluate your teammates.
              <ul>
                <li>Evaluate your teammates based on the provided criteria.</li>
                <li>Offer constructive feedback through public comments.</li>
                <li>Include a self-assessment as part of your evaluation.</li>
                <li>
                  Peer evaluations can only be submitted for the previous week. Missed evaluations
                  cannot be made up.
                </li>
                <li>Private comments are visible only to the instructor.</li>
              </ul>
            </div>
            <div>
              Click "My Evaluations" to view how your teammates evaluated you and your scores.
              <ul>
                <li>
                  The "Average Total Score" is used to calculate your final score of this course.
                </li>
              </ul>
            </div>
          </el-card>

          <!-- How the requirement editor's section locks work (BR-edit-lock-required, BR-lock-expiry), as the editor
               behaves today: a list section's Add, Edit and Remove also need the lock. -->
          <el-card>
            <template #header>
              <div class="card-header">
                <span>Requirements</span>
              </div>
            </template>
            <div>
              Click "Requirements" > "Documents" to open your team's documents.
              <ul>
                <li>
                  Read a section's Guidance first. It explains what belongs in that section and what
                  belongs somewhere else.
                </li>
                <li>
                  To edit a section, click <strong>Lock</strong> first. Only one teammate can edit a
                  section at a time.
                </li>
                <li>
                  If a teammate already holds the lock, you'll see their name and when the lock
                  expires. Work on another section, or check back later.
                </li>
                <li>
                  A lock lasts 15 minutes after you take it or last save, and leaving the section
                  releases it. Click <strong>Save</strong> often (Ctrl+S works too).
                </li>
                <li>
                  Saving doesn't release the lock. When you're done, click
                  <strong>Unlock</strong> so a teammate can take over.
                </li>
                <li>
                  In a list section (like Business Objectives), each requirement is saved as soon as
                  you add or edit it.
                </li>
              </ul>
            </div>
          </el-card>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts"></script>

<style lang="scss" scoped>
.content {
  padding: 20px;
  font-size: larger;
}

/* The three cards share one row, in equal columns; below 1200px of window width they stack in one column, since
   three columns there would be too narrow to read. */
.cards {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 16px;
  align-items: start;
}

@media (max-width: 1200px) {
  .cards {
    grid-template-columns: 1fr;
  }
}
</style>
