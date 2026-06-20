package com.ruoyi.education.service.portal;

import java.util.List;
import com.ruoyi.education.domain.EduCourse;
import com.ruoyi.education.domain.EduCourseComment;
import com.ruoyi.education.domain.EduCourseEnroll;
import com.ruoyi.education.domain.EduCourseFavorite;
import com.ruoyi.education.domain.EduCourseMaterial;
import com.ruoyi.education.domain.EduExam;
import com.ruoyi.education.domain.EduExamSubmit;
import com.ruoyi.education.domain.EduHomework;
import com.ruoyi.education.domain.EduHomeworkSubmit;
import com.ruoyi.education.domain.EduLiveRecord;
import com.ruoyi.education.domain.EduStudyRecord;
import com.ruoyi.education.domain.EduVideo;
import com.ruoyi.education.domain.EduVideoWatchRecord;
import com.ruoyi.education.domain.vo.course.CourseAccessResult;
import com.ruoyi.education.domain.vo.course.CourseContentItemVO;
import com.ruoyi.education.domain.vo.course.CourseFavoriteStatusVO;
import com.ruoyi.education.domain.vo.live.LivePlayInfoVO;
import com.ruoyi.education.domain.vo.portal.PortalExamDetailVO;
import com.ruoyi.education.domain.vo.study.StudentStudyReportVO;

/**
 * 学生端门户Service接口
 *
 * @author ruoyi
 */
public interface IEduPortalService
{
    public Long resolveCurrentStudentId();

    public List<EduCourse> selectPublishedCourseList(EduCourse eduCourse);

    public EduCourse selectPublishedCourse(Long courseId);

    public List<CourseContentItemVO> selectPublicCourseChapters(Long courseId);

    public List<CourseContentItemVO> selectCourseContent(Long courseId);

    public EduCourseEnroll enrollCourse(Long courseId);

    public CourseAccessResult checkCourseAccess(Long courseId);

    public List<EduCourseFavorite> selectFavoriteCourses();

    public List<EduCourseFavorite> selectFavoriteCourses(Long studentId);

    public CourseFavoriteStatusVO selectFavoriteStatus(Long courseId);

    public CourseFavoriteStatusVO favoriteCourse(Long courseId);

    public CourseFavoriteStatusVO cancelFavoriteCourse(Long courseId);

    public List<EduCourseComment> selectCourseComments(Long courseId);

    public EduCourseComment publishCourseComment(Long courseId, EduCourseComment eduCourseComment);

    public LivePlayInfoVO selectLivePlayInfo(Long roomId, String password);

    public EduLiveRecord enterLiveRoom(Long roomId, String password, String deviceType, String ipAddress);

    public EduLiveRecord leaveLiveRoom(Long roomId, Long recordId);

    public int saveStudyProgress(EduStudyRecord eduStudyRecord);

    public StudentStudyReportVO selectStudentStudyReport();

    public EduVideo selectVideoPlayInfo(Long videoId);

    public int saveVideoProgress(Long videoId, EduVideoWatchRecord eduVideoWatchRecord, String ipAddress);

    public List<EduCourseMaterial> selectCourseMaterials(Long courseId, EduCourseMaterial query);

    public List<EduCourseMaterial> selectCourseMaterials(Long courseId, EduCourseMaterial query, Long studentId);

    public EduCourseMaterial downloadCourseMaterial(Long courseId, Long materialId);

    public List<EduHomework> selectCourseHomeworks(Long courseId, EduHomework query);

    public List<EduHomework> selectCourseHomeworks(Long courseId, EduHomework query, Long studentId);

    public EduHomeworkSubmit submitHomework(Long courseId, Long homeworkId, EduHomeworkSubmit payload);

    public List<EduExam> selectCourseExams(Long courseId, EduExam query);

    public List<EduExam> selectCourseExams(Long courseId, EduExam query, Long studentId);

    public PortalExamDetailVO selectExamDetail(Long courseId, Long examId);

    public EduExamSubmit submitExam(Long courseId, Long examId, EduExamSubmit payload);
}

