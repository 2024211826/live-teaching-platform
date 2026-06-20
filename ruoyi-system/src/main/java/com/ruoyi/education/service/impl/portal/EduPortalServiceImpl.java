package com.ruoyi.education.service.impl.portal;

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
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.education.service.user.IEduCurrentUserService;
import com.ruoyi.education.service.portal.IEduPortalService;
import com.ruoyi.education.service.impl.portal.EduPortalCourseService;
import com.ruoyi.education.service.impl.portal.EduPortalLiveService;
import com.ruoyi.education.service.impl.portal.EduPortalStudyService;
import com.ruoyi.education.service.impl.portal.EduPortalTeachingResourceService;
import com.ruoyi.education.service.impl.portal.EduPortalVideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 学生端门户Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduPortalServiceImpl implements IEduPortalService
{
    @Autowired
    private EduPortalCourseService eduPortalCourseService;

    @Autowired
    private EduPortalLiveService eduPortalLiveService;

    @Autowired
    private EduPortalStudyService eduPortalStudyService;

    @Autowired
    private EduPortalVideoService eduPortalVideoService;

    @Autowired
    private EduPortalTeachingResourceService eduPortalTeachingResourceService;

    @Autowired
    private IEduCurrentUserService eduCurrentUserService;

    @Override
    public Long resolveCurrentStudentId()
    {
        return resolveStudentId();
    }

    @Override
    public List<EduCourse> selectPublishedCourseList(EduCourse eduCourse)
    {
        return eduPortalCourseService.selectPublishedCourseList(eduCourse);
    }

    @Override
    public EduCourse selectPublishedCourse(Long courseId)
    {
        return eduPortalCourseService.selectPublishedCourse(courseId);
    }

    @Override
    public List<CourseContentItemVO> selectPublicCourseChapters(Long courseId)
    {
        return eduPortalCourseService.selectPublicCourseChapters(courseId);
    }

    @Override
    public List<CourseContentItemVO> selectCourseContent(Long courseId)
    {
        return eduPortalCourseService.selectCourseContent(courseId, resolveStudentId());
    }

    @Override
    public EduCourseEnroll enrollCourse(Long courseId)
    {
        return eduPortalCourseService.enrollCourse(courseId, resolveStudentId());
    }

    @Override
    public CourseAccessResult checkCourseAccess(Long courseId)
    {
        return eduPortalCourseService.checkCourseAccess(courseId, resolveStudentId());
    }

    @Override
    public List<EduCourseFavorite> selectFavoriteCourses()
    {
        return selectFavoriteCourses(resolveStudentId());
    }

    @Override
    public List<EduCourseFavorite> selectFavoriteCourses(Long studentId)
    {
        return eduPortalCourseService.selectFavoriteCourses(studentId);
    }

    @Override
    public CourseFavoriteStatusVO selectFavoriteStatus(Long courseId)
    {
        return eduPortalCourseService.selectFavoriteStatus(courseId, resolveStudentId());
    }

    @Override
    public CourseFavoriteStatusVO favoriteCourse(Long courseId)
    {
        return eduPortalCourseService.favoriteCourse(courseId, resolveStudentId());
    }

    @Override
    public CourseFavoriteStatusVO cancelFavoriteCourse(Long courseId)
    {
        return eduPortalCourseService.cancelFavoriteCourse(courseId, resolveStudentId());
    }

    @Override
    public List<EduCourseComment> selectCourseComments(Long courseId)
    {
        return eduPortalCourseService.selectCourseComments(courseId);
    }

    @Override
    public EduCourseComment publishCourseComment(Long courseId, EduCourseComment eduCourseComment)
    {
        return eduPortalCourseService.publishCourseComment(courseId, eduCourseComment, resolveStudentId());
    }

    @Override
    public LivePlayInfoVO selectLivePlayInfo(Long roomId, String password)
    {
        return eduPortalLiveService.selectLivePlayInfo(roomId, resolveStudentId(), password);
    }

    @Override
    public EduLiveRecord enterLiveRoom(Long roomId, String password, String deviceType, String ipAddress)
    {
        return eduPortalLiveService.enterLiveRoom(roomId, resolveStudentId(), getCurrentUserId(), password, deviceType,
                ipAddress);
    }

    @Override
    public EduLiveRecord leaveLiveRoom(Long roomId, Long recordId)
    {
        return eduPortalLiveService.leaveLiveRoom(roomId, recordId, resolveStudentId(), getCurrentUserId());
    }

    @Override
    public int saveStudyProgress(EduStudyRecord eduStudyRecord)
    {
        eduStudyRecord.setStudentId(resolveStudentId());
        return eduPortalStudyService.saveStudyProgress(eduStudyRecord, getCurrentUserId());
    }

    @Override
    public StudentStudyReportVO selectStudentStudyReport()
    {
        return eduPortalStudyService.selectStudentStudyReport(resolveStudentId());
    }

    @Override
    public EduVideo selectVideoPlayInfo(Long videoId)
    {
        return eduPortalVideoService.selectVideoPlayInfo(videoId, resolveStudentId());
    }

    @Override
    public int saveVideoProgress(Long videoId, EduVideoWatchRecord eduVideoWatchRecord, String ipAddress)
    {
        return eduPortalVideoService.saveVideoProgress(videoId, eduVideoWatchRecord, resolveStudentId(),
                getCurrentUserId(), ipAddress);
    }

    @Override
    public List<EduCourseMaterial> selectCourseMaterials(Long courseId, EduCourseMaterial query)
    {
        return selectCourseMaterials(courseId, query, resolveStudentId());
    }

    @Override
    public List<EduCourseMaterial> selectCourseMaterials(Long courseId, EduCourseMaterial query, Long studentId)
    {
        return eduPortalTeachingResourceService.selectCourseMaterials(courseId, query, studentId);
    }

    @Override
    public EduCourseMaterial downloadCourseMaterial(Long courseId, Long materialId)
    {
        return eduPortalTeachingResourceService.downloadCourseMaterial(courseId, materialId, resolveStudentId());
    }

    @Override
    public List<EduHomework> selectCourseHomeworks(Long courseId, EduHomework query)
    {
        return selectCourseHomeworks(courseId, query, resolveStudentId());
    }

    @Override
    public List<EduHomework> selectCourseHomeworks(Long courseId, EduHomework query, Long studentId)
    {
        return eduPortalTeachingResourceService.selectCourseHomeworks(courseId, query, studentId);
    }

    @Override
    public EduHomeworkSubmit submitHomework(Long courseId, Long homeworkId, EduHomeworkSubmit payload)
    {
        return eduPortalTeachingResourceService.submitHomework(courseId, homeworkId, payload, resolveStudentId(),
                getCurrentUserId(), getCurrentUsername());
    }

    @Override
    public List<EduExam> selectCourseExams(Long courseId, EduExam query)
    {
        return selectCourseExams(courseId, query, resolveStudentId());
    }

    @Override
    public List<EduExam> selectCourseExams(Long courseId, EduExam query, Long studentId)
    {
        return eduPortalTeachingResourceService.selectCourseExams(courseId, query, studentId);
    }

    @Override
    public PortalExamDetailVO selectExamDetail(Long courseId, Long examId)
    {
        return eduPortalTeachingResourceService.selectExamDetail(courseId, examId, resolveStudentId());
    }

    @Override
    public EduExamSubmit submitExam(Long courseId, Long examId, EduExamSubmit payload)
    {
        return eduPortalTeachingResourceService.submitExam(courseId, examId, payload, resolveStudentId(),
                getCurrentUserId(), getCurrentUsername());
    }

    private Long resolveStudentId()
    {
        return eduCurrentUserService.resolveStudentId();
    }

    private Long getCurrentUserId()
    {
        return eduCurrentUserService.getCurrentUserId();
    }

    private String getCurrentUsername()
    {
        return SecurityUtils.getUsername();
    }
}


